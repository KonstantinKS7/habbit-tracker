package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Calendar;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.JDBCTemplate;

import java.time.LocalDate;
import java.util.Map;

@AllArgsConstructor
public class CalendarRepositoryImpl implements CalendarRepository{
    private JDBCTemplate jdbcTemplate;

    private static final String SQL_GET_COMPLETION_DATA = """
            SELECT log_date, completed_value 
            FROM habit_logs 
            WHERE user_habit_id = ? 
            AND log_date BETWEEN ? AND ?
            """;

    private static final String SQL_GET_COMPLETED_DAYS_COUNT = """
            SELECT COUNT(DISTINCT log_date) 
            FROM habit_logs 
            WHERE user_habit_id = ? 
            AND completed_value > 0 
            AND log_date BETWEEN ? AND ?
            """;

    private static final String SQL_GET_CURRENT_STREAK_FOR_HABIT = """
            SELECT COUNT(*) FROM (
            SELECT log_date,
               ROW_NUMBER() OVER (ORDER BY log_date DESC) as rn
            FROM habit_logs
            WHERE user_habit_id = ?
            AND completed_value > ?   -- ЛЮБОЕ выполнение
            AND log_date <= ?
            ) dates
            WHERE log_date = ?::date - INTERVAL '1 day' * (rn - 1)
            """;


    @Override
    public Map<LocalDate, Integer> getCompletionDataForPeriod(Long habitId, LocalDate startDate, LocalDate endDate) {
        return jdbcTemplate.queryForDateIntMap(SQL_GET_COMPLETION_DATA, habitId, startDate, endDate);
    }

    @Override
    public int getCompletedDaysCount(Long habitId, LocalDate startDate, LocalDate endDate) {
        return jdbcTemplate.queryForInt(SQL_GET_COMPLETED_DAYS_COUNT, habitId, startDate, endDate);
    }

    @Override
    public int getCurrentStreakForHabit(Long habitId, int targetValue, LocalDate untilDate) {
        if (habitId == null || untilDate == null) {
            return 0;
        }

        Integer streak = jdbcTemplate.queryForInt(SQL_GET_CURRENT_STREAK_FOR_HABIT,
                habitId, targetValue, untilDate, untilDate);
        return streak != null ? streak : 0;
    }
}
