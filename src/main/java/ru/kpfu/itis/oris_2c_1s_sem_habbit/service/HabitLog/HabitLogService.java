package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.HabitLog;

import java.time.LocalDate;
import java.util.Optional;

public interface HabitLogService {

    // Отметка выполнения
    boolean markAsCompleted(Long habitId, LocalDate date);
    boolean unmarkCompletion(Long habitId, LocalDate date);

    // Проверка статуса выполнения
    boolean isCompletedOnDate(Long habitId, LocalDate date);
    boolean isCompletedToday(Long habitId);
    Optional<Integer> getCurrentStreakForUser(Long userId);

    // Получение статистики
    Optional<Integer> getCurrentStreak(Long habitId);
    int getCompletionCount(Long habitId, LocalDate date);
    int getTodayCompletionCount(Long habitId);
}