package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.HabitLog;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.HabitLog.HabitLogRepository;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.UserHabit.UserHabitService;

import java.time.LocalDate;
import java.util.Optional;

@AllArgsConstructor
public class  HabitLogServiceImpl implements HabitLogService {


    private final HabitLogRepository habitLogRepository;
    private final UserHabitService userHabitService;

    @Override
    public boolean markAsCompleted(Long habitId, LocalDate date) {
        if (habitId == null || date == null || date.isAfter(LocalDate.now())) {
            return false;
        }

        try {
            habitLogRepository.saveCompletion(habitId, date);
            return true;
        } catch (Exception e) {
            System.err.println("Failed to mark habit as completed: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean unmarkCompletion(Long habitId, LocalDate date) {
        if (habitId == null || date == null || date.isAfter(LocalDate.now())) {
            return false;
        }

        try {
            habitLogRepository.deleteCompletion(habitId, date);
            return true;
        } catch (Exception e) {
            System.err.println("Failed to unmark habit completion: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean isCompletedOnDate(Long habitId, LocalDate date) {
        if (habitId == null || date == null) {
            return false;
        }
        return getCompletionCount(habitId, date) > 0;
    }

    @Override
    public boolean isCompletedToday(Long habitId) {
        return isCompletedOnDate(habitId, LocalDate.now());
    }

    @Override
    public Optional<Integer> getCurrentStreakForUser(Long userId) {
        if (userId == null) {
            return Optional.empty();
        }

        return Optional.of(0);
    }

    @Override
    public Optional<Integer> getCurrentStreak(Long habitId) {
        if (habitId == null) {
            return Optional.empty();
        }

        return userHabitService.getUserHabitByHabitId(habitId)
                .map(habit -> habitLogRepository.calculateCurrentStreak(habitId, habit.getTargetValue()));
    }

    @Override
    public int getCompletionCount(Long habitId, LocalDate date) {
        if (habitId == null || date == null) {
            return 0;
        }
        Integer count = habitLogRepository.getCompletionCount(habitId, date);
        return count != null ? count : 0;
    }

    @Override
    public int getTodayCompletionCount(Long habitId) {
        return getCompletionCount(habitId, LocalDate.now());
    }
}