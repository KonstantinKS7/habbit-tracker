package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Habit;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Habit;

import java.util.List;
import java.util.Optional;

public interface HabitService {
    List<Habit> getAllHabits();

    List<Habit> getHabitsByCategory(Long categoryId);

    Optional<Habit> getHabitById(Long habitId);
}
