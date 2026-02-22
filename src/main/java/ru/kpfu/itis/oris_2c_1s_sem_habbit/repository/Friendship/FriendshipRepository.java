package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Friendship;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Friendship;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface FriendshipRepository extends CrudRepository<Friendship, Long> {
    Optional<Friendship> findByUsers(Long user1Id, Long user2Id);
    List<Friendship> findFriendsByUserId(Long userId);
    List<Friendship> findPendingRequestsByUserId(Long userId);
    List<Friendship> findSentRequestsByUserId(Long userId);
    boolean existsFriendshipBetween(Long user1Id, Long user2Id);
}
