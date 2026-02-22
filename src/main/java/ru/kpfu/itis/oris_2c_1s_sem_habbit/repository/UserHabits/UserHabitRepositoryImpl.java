package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.UserHabits;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.DTO.HabitDto;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.JDBCTemplate;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.UserHabit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.RowMapper;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class UserHabitRepositoryImpl implements UserHabitRepository {
    private JDBCTemplate jdbcTemplate;
    private RowMapper<UserHabit> userHabitRowMapper;

    //language=SQL
    private static final String SQL_FIND_ALL_BY_USER_ID = "SELECT * FROM user_habits WHERE user_id = ?";
    //language=SQL
    private static final String SQL_FIND_BY_ACTIVE_STATUS = "SELECT * FROM user_habits WHERE user_id = ? AND is_active = ?";
    //language=SQL
    private static final String SQL_FIND_ACTIVE_BY_USER_ID = "SELECT * FROM user_habits WHERE user_id = ? AND is_active = true";
    //language=SQL
    private static final String SQL_COUNT_TODAY_COMPLETED_HABITS = "SELECT COUNT(DISTINCT hl.user_habit_id) " +
                    "FROM habit_logs hl " +
                    "JOIN user_habits uh ON hl.user_habit_id = uh.id " +
                    "WHERE uh.user_id = ? AND hl.log_date = CURRENT_DATE";
    //language=SQL
    private static final String SQL_SAVE_USER_HABIT = "INSERT INTO user_habits (user_id, habit_id, custom_name, description, target_value, start_date, is_active) " +
                    "VALUES (?, ?, ?, ?, ?, CURRENT_DATE, true)";
    //language=SQL
    private static final String SQL_FIND_HABIT_BY_ID = "SELECT * FROM user_habits WHERE id = ?";
    //language=SQL
    private static final String SQL_DELETE_BY_ID = "DELETE FROM user_habits WHERE id = ?";
    //language=SQL
    private static final String SQL_UPDATE_WHERE_ID = "UPDATE user_habits SET custom_name = ?, description = ?, target_value = ?, is_active = ? WHERE id = ?";


    @Override
    public List<UserHabit> findAllByUserId(Long userId) {
        return jdbcTemplate.execute(SQL_FIND_ALL_BY_USER_ID, userHabitRowMapper, userId);
    }

    @Override
    public List<UserHabit> findByActiveStatusByUserId(Long userId, boolean isActive) {
        return jdbcTemplate.execute(SQL_FIND_BY_ACTIVE_STATUS, userHabitRowMapper, userId, isActive);
    }

    @Override
    public List<UserHabit> findByActiveByUserId(Long userId) {
        return jdbcTemplate.execute(SQL_FIND_ACTIVE_BY_USER_ID, userHabitRowMapper, userId);
    }

    @Override
    public int countTodayCompletedHabits(Long userId) {
        return jdbcTemplate.queryForInt(SQL_COUNT_TODAY_COMPLETED_HABITS, userId);
    }

    @Override
    public boolean saveUserHabit(Long userId, HabitDto habitDto) {
        return jdbcTemplate.executeUpdate(SQL_SAVE_USER_HABIT,
                userId,
                habitDto.getHabitId(),
                habitDto.getCustomName(),
                habitDto.getDescription(),
                habitDto.getTargetValue());
    }

    @Override
    public Optional<UserHabit> getById(Long userHabitId) {
        return jdbcTemplate.executeOptional(SQL_FIND_HABIT_BY_ID, userHabitRowMapper, userHabitId);
    }

    @Override
    public boolean update(UserHabit userHabit) {
        return jdbcTemplate.executeUpdate(SQL_UPDATE_WHERE_ID,
                userHabit.getCustomName(),
                userHabit.getDescription(),
                userHabit.getTargetValue(),
                userHabit.isActive(),
                userHabit.getId());
    }

    @Override
    public boolean delete(Long id) {
        return jdbcTemplate.executeUpdate(SQL_DELETE_BY_ID, id);
    }

    @Override
    public boolean save(UserHabit entity) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public List<UserHabit> getAll() {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}