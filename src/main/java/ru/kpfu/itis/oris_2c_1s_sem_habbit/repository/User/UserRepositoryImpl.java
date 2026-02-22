package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.User;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.JDBCTemplate;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.RowMapper;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class UserRepositoryImpl implements UserRepository {
    private JDBCTemplate jdbcTemplate;
    private RowMapper<User> userRowMapper;

    private static final String SAVE_USER_BY_EMAIL_AND_PASSWORD = "insert into users (username, email, password_hash) values (?, ?, ?)";

    private static final String SQL_FIND_USER_BY_EMAIL = "select * from users where email = ?";

    private static final String SQL_FIND_USER_BY_USERNAME = "select * from users where username = ?";

    private static final String SQL_UPDATE_SESSION = "update users set session_id = ? where id = ?";

    private static final String SQL_FIND_USER_BY_SESSION_ID = "select * from users where session_id = ?";

    private static final String SQL_FIND_USER_BY_ID = "select * from users where id = ?";

    private static final String SQL_GET_ALL_USERS = "select * from users order by id";

    private static final String SQL_UPDATE_USER = "update users set username = ?, email = ?, role = ? where id = ?";

    private static final String SQL_DELETE_USER = "delete from users where id = ?";

    private static final String SQL_COUNT_USERS = "select count(*) from users";


    @Override
    public Optional<User> findByEmail(String email) {
        return jdbcTemplate.executeOptional(SQL_FIND_USER_BY_EMAIL, userRowMapper, email);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return jdbcTemplate.executeOptional(SQL_FIND_USER_BY_USERNAME, userRowMapper, username);
    }

    @Override
    public boolean updateSessionId(Long id, String sessionId) {
        return jdbcTemplate.executeUpdate(SQL_UPDATE_SESSION, sessionId, id);
    }

    @Override
    public Optional<User> findBySessionId(String sessionId) {
        return jdbcTemplate.executeOptional(SQL_FIND_USER_BY_SESSION_ID, userRowMapper, sessionId);
    }

    @Override
    public int getTotalCount() {
        Integer count = jdbcTemplate.queryForInt(SQL_COUNT_USERS);
        return count != null ? count : 0;
    }

    @Override
    public boolean save(User user) {
        return jdbcTemplate.executeUpdate(SAVE_USER_BY_EMAIL_AND_PASSWORD, user.getUsername(), user.getEmail(), user.getPasswordHash());
    }

    @Override
    public Optional<User> getById(Long id) {
        return jdbcTemplate.executeOptional(SQL_FIND_USER_BY_ID, userRowMapper, id);
    }

    @Override
    public List<User> getAll() {
        return jdbcTemplate.execute(SQL_GET_ALL_USERS, userRowMapper);
    }

    @Override
    public boolean update(User user) {
        return jdbcTemplate.executeUpdate(SQL_UPDATE_USER,
                user.getUsername(),
                user.getEmail(),
                user.getRole().name(),
                user.getId());    }

    @Override
    public boolean delete(Long id) {
        return jdbcTemplate.executeUpdate(SQL_DELETE_USER, id);
    }
}
