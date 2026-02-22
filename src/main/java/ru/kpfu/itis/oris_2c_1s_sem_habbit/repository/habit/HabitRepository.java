package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.habit;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Habit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface HabitRepository extends CrudRepository<Habit, Long> {
    List<Habit> findByCategoryId(Long categoryId);

    Optional<Habit> findById(Long id);
}

