package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Friendship;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Friendship;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.enums.FriendshipStatus;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Friendship.FriendshipRepository;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.User.UserService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@AllArgsConstructor
public class FriendshipServiceImpl implements FriendshipService {
    private final FriendshipRepository friendshipRepository;
    private final UserService userService;

    @Override
    public boolean sendFriendRequest(Long fromUserId, Long toUserId) {

        if (!isValidFriendRequest(fromUserId, toUserId)) {
            return false;
        }


        Optional<User> fromUser = userService.getUserById(fromUserId);
        Optional<User> toUser = userService.getUserById(toUserId);


        if (fromUser.isEmpty() || toUser.isEmpty()) {
            return false;
        }

        Friendship friendship = Friendship.builder()
                .user1(fromUser.get())
                .user2(toUser.get())
                .status(FriendshipStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        boolean result = friendshipRepository.save(friendship);

        return result;
    }

    private boolean isValidFriendRequest(Long fromUserId, Long toUserId) {

        if (fromUserId.equals(toUserId)) {
            return false;
        }

        Optional<Friendship> existingFriendship = friendshipRepository.findByUsers(fromUserId, toUserId);
        if (existingFriendship.isPresent()) {
            FriendshipStatus status = existingFriendship.get().getStatus();
            boolean allowed = (status == FriendshipStatus.REJECTED);
            return allowed;
        }
        return true;
    }


    @Override
    public boolean acceptFriendRequest(Long friendshipId, Long userId) {
        return friendshipRepository.getById(friendshipId)
                .filter(friendship -> canAcceptRequest(friendship, userId))
                .map(friendship -> {
                    friendship.setStatus(FriendshipStatus.ACCEPTED);
                    return friendshipRepository.update(friendship);
                })
                .orElse(false);
    }

    @Override
    public boolean rejectFriendRequest(Long friendshipId, Long userId) {
        Optional<Friendship> friendshipOpt = friendshipRepository.getById(friendshipId);

        if (friendshipOpt.isEmpty()) {
            return false;
        }

        Friendship friendship = friendshipOpt.get();

        if (!friendship.getUser2().getId().equals(userId)) {
            return false;
        }

        return friendshipRepository.delete(friendshipId);
    }

    @Override
    public boolean removeFriend(Long friendshipId, Long userId) {
        Optional<Friendship> friendshipOpt = friendshipRepository.getById(friendshipId);

        if (friendshipOpt.isEmpty()) {
            return false;
        }

        Friendship friendship = friendshipOpt.get();

        boolean isParticipant = friendship.getUser1().getId().equals(userId) ||
                friendship.getUser2().getId().equals(userId);

        if (!isParticipant) {
            return false;
        }

        return friendshipRepository.delete(friendshipId);
    }

    @Override
    public List<Friendship> getFriendships(Long userId) {
        return friendshipRepository.findFriendsByUserId(userId);
    }

    @Override
    public List<User> getFriends(Long userId) {
        List<Friendship> friendships = friendshipRepository.findFriendsByUserId(userId);

        return friendships.stream()
                .map(friendship -> {
                    // Определяем, кто из пользователей не является текущим
                    if (friendship.getUser1().getId().equals(userId)) {
                        return friendship.getUser2();
                    } else {
                        return friendship.getUser1();
                    }
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<Friendship> getPendingRequests(Long userId) {
        return friendshipRepository.findPendingRequestsByUserId(userId);
    }

    @Override
    public List<Friendship> getSentRequests(Long userId) {
        return List.of();
    }

    @Override
    public boolean areFriends(Long user1Id, Long user2Id) {
        return friendshipRepository.existsFriendshipBetween(user1Id, user2Id);
    }

    @Override
    public boolean hasPendingRequest(Long fromUserId, Long toUserId) {
        Optional<Friendship> friendship = friendshipRepository.findByUsers(fromUserId, toUserId);
        return friendship.isPresent() && friendship.get().getStatus() == FriendshipStatus.PENDING;
    }

    @Override
    public Optional<FriendshipStatus> getFriendshipStatus(Long user1Id, Long user2Id) {
        return friendshipRepository.findByUsers(user1Id, user2Id)
                .map(Friendship::getStatus);
    }

    private boolean canAcceptRequest(Friendship friendship, Long userId) {
        return friendship.getUser2().getId().equals(userId) &&
                friendship.getStatus() == FriendshipStatus.PENDING;
    }

}