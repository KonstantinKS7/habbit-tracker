package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.HabitLog;

import java.time.LocalDate;
import java.util.Map;

public interface HabitLogRepository {
    void saveCompletion(Long habitId, LocalDate date);

    void deleteCompletion(Long habitId, LocalDate date);

    boolean isCompletedOnDate(Long habitId, LocalDate data);

    int calculateCurrentStreak(Long habitId, int targetValue);

    int getCompletionCount(Long habitId, LocalDate data);

}
