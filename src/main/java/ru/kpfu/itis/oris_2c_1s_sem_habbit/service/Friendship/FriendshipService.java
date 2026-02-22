package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Friendship;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Friendship;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.enums.FriendshipStatus;

import java.util.List;
import java.util.Optional;

public interface FriendshipService {
    boolean sendFriendRequest(Long fromUserId, Long toUserId);
    boolean acceptFriendRequest(Long friendshipId, Long userId);
    boolean rejectFriendRequest(Long friendshipId, Long userId);
    boolean removeFriend(Long friendshipId, Long userId);

    // Получение данных
    List<Friendship> getFriendships(Long userId);
    List<User> getFriends(Long userId);
    List<Friendship> getPendingRequests(Long userId);
    List<Friendship> getSentRequests(Long userId);
    boolean areFriends(Long user1Id, Long user2Id);
    boolean hasPendingRequest(Long fromUserId, Long toUserId);
    Optional<FriendshipStatus> getFriendshipStatus(Long user1Id, Long user2Id);
}
