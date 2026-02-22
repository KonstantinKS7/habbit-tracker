package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Friendship;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.JDBCTemplate;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Friendship;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.impl.FriendshipMapper;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class FriendshipRepositoryImpl implements FriendshipRepository {

    private JDBCTemplate jdbcTemplate;
    private FriendshipMapper friendshipRowMapper;

    private static final String SQL_SAVE =
            "INSERT INTO friends (user_id, friend_id, status, created_at) VALUES (?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE friends SET status = ? WHERE id = ?";

    private static final String SQL_DELETE =
            "DELETE FROM friends WHERE id = ?";

    private static final String SQL_FIND_BY_ID =
            "SELECT f.*, u1.username as user_username, u2.username as friend_username " +
                    "FROM friends f " +
                    "JOIN users u1 ON f.user_id = u1.id " +
                    "JOIN users u2 ON f.friend_id = u2.id " +
                    "WHERE f.id = ?";

    private static final String SQL_FIND_BY_USERS =
            "SELECT f.*, u1.username as user_username, u2.username as friend_username " +
                    "FROM friends f " +
                    "JOIN users u1 ON f.user_id = u1.id " +
                    "JOIN users u2 ON f.friend_id = u2.id " +
                    "WHERE (f.user_id = ? AND f.friend_id = ?) OR (f.user_id = ? AND f.friend_id = ?)";

    private static final String SQL_FIND_FRIENDS_BY_USER =
            "SELECT f.*, u1.username as user_username, u2.username as friend_username " +
                    "FROM friends f " +
                    "JOIN users u1 ON f.user_id = u1.id " +
                    "JOIN users u2 ON f.friend_id = u2.id " +
                    "WHERE (f.user_id = ? OR f.friend_id = ?) AND f.status = 'ACCEPTED'";

    private static final String SQL_FIND_PENDING_REQUESTS =
            "SELECT f.*, u1.username as user_username, u2.username as friend_username " +
                    "FROM friends f " +
                    "JOIN users u1 ON f.user_id = u1.id " +
                    "JOIN users u2 ON f.friend_id = u2.id " +
                    "WHERE f.friend_id = ? AND f.status = 'PENDING'";

    private static final String SQL_EXISTS_FRIENDSHIP =
            "SELECT COUNT(*) FROM friends WHERE " +
                    "((user_id = ? AND friend_id = ?) OR (user_id = ? AND friend_id = ?))";

    @Override
    public Optional<Friendship> findByUsers(Long user1Id, Long user2Id) {
        return jdbcTemplate.executeOptional(SQL_FIND_BY_USERS, friendshipRowMapper,
                user1Id, user2Id, user2Id, user1Id);
    }

    @Override
    public List<Friendship> findFriendsByUserId(Long userId) {
        return jdbcTemplate.execute(SQL_FIND_FRIENDS_BY_USER, friendshipRowMapper, userId, userId);
    }

    @Override
    public List<Friendship> findPendingRequestsByUserId(Long userId) {
        return jdbcTemplate.execute(SQL_FIND_PENDING_REQUESTS, friendshipRowMapper, userId);
    }

    @Override
    public boolean existsFriendshipBetween(Long user1Id, Long user2Id) {
        Integer count = jdbcTemplate.queryForInt(SQL_EXISTS_FRIENDSHIP, user1Id, user2Id, user2Id, user1Id);
        return count != null && count > 0;
    }

    @Override
    public Optional<Friendship> getById(Long id) {
        return jdbcTemplate.executeOptional(SQL_FIND_BY_ID, friendshipRowMapper, id);
    }

    @Override
    public boolean save(Friendship friendship) {
        return jdbcTemplate.executeUpdate(SQL_SAVE,
                friendship.getUser1().getId(),
                friendship.getUser2().getId(),
                friendship.getStatus().name(), // Будет "PENDING", "ACCEPTED" и т.д.
                friendship.getCreatedAt());
    }

    @Override
    public boolean update(Friendship friendship) {
        return jdbcTemplate.executeUpdate(SQL_UPDATE,
                friendship.getStatus().name(), // Будет "PENDING", "ACCEPTED" и т.д.
                friendship.getId());
    }

    @Override
    public boolean delete(Long id) {
        return jdbcTemplate.executeUpdate(SQL_DELETE, id);
    }

    @Override
    public List<Friendship> getAll() {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public List<Friendship> findSentRequestsByUserId(Long userId) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}