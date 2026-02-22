package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.UserHabit;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.DTO.HabitDto;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.UserHabit;

import java.util.List;
import java.util.Optional;

public interface UserHabitService {

    List<UserHabit> findAllByUserId(Long userId);
    List<UserHabit> findByActiveStatusByUserId(Long userId, boolean isActive);
    List<UserHabit> findByActiveByUserId(Long userId);
    Optional<UserHabit> getUserHabitByHabitId(Long habitId);

    Optional<UserHabit> toggleHabitStatus(Long habitId);
    int countTodayCompletedHabits(Long userId);

    boolean createFromExistingHabit(Long userId, Long habitId, String description, Integer targetValue);
    boolean createCustomHabit(Long userId, String customName, String description,
                              Integer targetValue, Long categoryId);
    boolean createUserHabit(Long userId, HabitDto habitDto);

    boolean updateUserHabit(UserHabit userHabit);
    boolean deleteUserHabit(Long habitId);

    boolean doesHabitBelongToUser(Long habitId, Long userId);
}