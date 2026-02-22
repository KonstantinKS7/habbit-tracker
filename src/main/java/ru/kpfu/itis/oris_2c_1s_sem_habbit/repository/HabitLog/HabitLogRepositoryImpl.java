package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.HabitLog;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.JDBCTemplate;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.UserHabit.UserHabitService;


import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@AllArgsConstructor
public class HabitLogRepositoryImpl implements HabitLogRepository {
    private JDBCTemplate jdbcTemplate;

    private static final String SQL_SAVE_LOG = "insert into habit_logs (user_habit_id, log_date, completed_value) values (?, ?, 1)" +
            "on conflict (user_habit_id, log_date) do update set completed_value = habit_logs.completed_value + 1";

    private static final String SQL_DELETE_LOG = "delete from habit_logs where user_habit_id = ? and log_date = ?;";

    private static final String SQL_COUNT_OF_COMPLETION = "SELECT COALESCE(completed_value, 0) FROM habit_logs " +
            "WHERE user_habit_id = ? AND log_date = ?";

    private static final String SQL_FIND_STREAK = """
            SELECT COUNT(*) FROM (
        SELECT log_date,
               ROW_NUMBER() OVER (ORDER BY log_date DESC) as rn
        FROM habit_logs 
        WHERE user_habit_id = ? 
        AND completed_value >= ? 
        AND log_date <= CURRENT_DATE
    ) dates
    WHERE log_date = CURRENT_DATE - INTERVAL '1 day' * (rn - 1)
    """;

    @Override
    public void saveCompletion(Long habitId, LocalDate date) {
        jdbcTemplate.executeUpdate(SQL_SAVE_LOG, habitId, date);
    }

    @Override
    public void deleteCompletion(Long habitId, LocalDate date) {
        jdbcTemplate.executeUpdate(SQL_DELETE_LOG, habitId, date);
    }

    @Override
    public boolean isCompletedOnDate(Long habitId, LocalDate data) {
        return getCompletionCount(habitId, data) > 0;
    }

    @Override
    public int calculateCurrentStreak(Long habitId, int targetValue) {
        return jdbcTemplate.queryForInt(SQL_FIND_STREAK, habitId, targetValue);
    }

    @Override
    public int getCompletionCount(Long habitId, LocalDate data) {
        return jdbcTemplate.queryForInt(SQL_COUNT_OF_COMPLETION, habitId, data);
    }
}
