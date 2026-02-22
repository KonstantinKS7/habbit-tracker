package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.UserHabits;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.DTO.HabitDto;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.UserHabit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.CrudRepository;

import java.util.List;

public interface UserHabitRepository extends CrudRepository<UserHabit, Long> {
    List<UserHabit> findByActiveByUserId(Long habitId);

    int countTodayCompletedHabits(Long userId);

    boolean saveUserHabit(Long userId, HabitDto habitDto);

    List<UserHabit> findAllByUserId(Long userId);

    List<UserHabit> findByActiveStatusByUserId(Long userId, boolean isActive);

}
