package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Habit;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Habit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.UserHabit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.habit.HabitRepository;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class HabitServiceImpl implements HabitService {
    private HabitRepository habitRepository;

    @Override
    public List<Habit> getAllHabits() {
        return habitRepository.getAll();
    }

    @Override
    public List<Habit> getHabitsByCategory(Long categoryId) {
        return habitRepository.findByCategoryId(categoryId);
    }

    @Override
    public Optional<Habit> getHabitById(Long habitId) {
        return habitRepository.findById(habitId);
    }
}
