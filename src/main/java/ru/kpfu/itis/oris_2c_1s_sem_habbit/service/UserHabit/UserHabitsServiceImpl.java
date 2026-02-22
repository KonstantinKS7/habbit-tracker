package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.UserHabit;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.DTO.HabitDto;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Habit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.UserHabit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.UserHabits.UserHabitRepository;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Habit.HabitService;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@AllArgsConstructor
public class UserHabitsServiceImpl implements UserHabitService {
    private final UserHabitRepository userHabitRepository;
    private final HabitService habitService;

    @Override
    public List<UserHabit> findAllByUserId(Long userId) {
        return userHabitRepository.findAllByUserId(userId);
    }

    @Override
    public List<UserHabit> findByActiveStatusByUserId(Long userId, boolean isActive) {
        return userHabitRepository.findByActiveStatusByUserId(userId, isActive);
    }

    @Override
    public List<UserHabit> findByActiveByUserId(Long userId) {
        return findByActiveStatusByUserId(userId, true);
    }

    @Override
    public Optional<UserHabit> toggleHabitStatus(Long habitId) {
        return getUserHabitByHabitId(habitId)
                .map(habit -> {
                    habit.setActive(!habit.isActive());
                    boolean updated = userHabitRepository.update(habit);
                    return updated ? habit : null;
                })
                .filter(Objects::nonNull);
    }

    @Override
    public boolean createFromExistingHabit(Long userId, Long habitId, String description, Integer targetValue) {
        Optional<Habit> habitOpt = habitService.getHabitById(habitId);
        if (habitOpt.isEmpty()) {
            return false;
        }
        HabitDto habitDto = buildHabitDtoFromExisting(habitOpt.get(), description, targetValue);
        return userHabitRepository.saveUserHabit(userId, habitDto);
    }

    @Override
    public boolean createCustomHabit(Long userId, String customName, String description,
                                     Integer targetValue, Long categoryId) {
        if (customName == null || customName.trim().isEmpty()) {
            return false;
        }

        HabitDto habitDto = HabitDto.builder()
                .customName(customName.trim())
                .description(description != null ? description.trim() : null)
                .targetValue(targetValue != null ? targetValue : 1)
                .categoryId(categoryId)
                .build();

        return userHabitRepository.saveUserHabit(userId, habitDto);
    }

    @Override
    public Optional<UserHabit> getUserHabitByHabitId(Long userHabitId) {
        return userHabitRepository.getById(userHabitId);
    }

    @Override
    public boolean deleteUserHabit(Long habitId) {
        try {
            userHabitRepository.delete(habitId);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean doesHabitBelongToUser(Long habitId, Long userId) {
        return getUserHabitByHabitId(habitId)
                .map(habit -> habit.getUser().getId().equals(userId))
                .orElse(false);
    }

    @Override
    public boolean createUserHabit(Long userId, HabitDto habitDto) {
        if (userId == null || habitDto == null) {
            return false;
        }
        return userHabitRepository.saveUserHabit(userId, habitDto);
    }

    @Override
    public boolean updateUserHabit(UserHabit userHabit) {
        if (userHabit == null || userHabit.getId() == null) {
            return false;
        }
        return userHabitRepository.update(userHabit);
    }

     private HabitDto buildHabitDtoFromExisting(Habit habit, String description, Integer targetValue) {
        return HabitDto.builder()
                .habitId(habit.getId())
                .customName(habit.getName())
                .description(description != null ? description : habit.getDescription())
                .targetValue(targetValue != null ? targetValue : habit.getTargetValue())
                .categoryId(habit.getCategory() != null ? habit.getCategory().getId() : null)
                .build();
    }

    @Override
    public int countTodayCompletedHabits(Long userId) {
        return userHabitRepository.countTodayCompletedHabits(userId);
    }
}