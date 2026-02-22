package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Calendar;

import java.time.LocalDate;
import java.util.Map;

public interface CalendarRepository {
    Map<LocalDate, Integer> getCompletionDataForPeriod(Long habitId, LocalDate startDate, LocalDate endDate);

    int getCompletedDaysCount(Long habitId, LocalDate startDate, LocalDate endDate);

    int getCurrentStreakForHabit(Long habitId, int targetValue, LocalDate untilDate);
}