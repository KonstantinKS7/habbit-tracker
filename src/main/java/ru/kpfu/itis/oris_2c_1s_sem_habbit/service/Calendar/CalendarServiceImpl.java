package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Calendar;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.UserHabit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Calendar.CalendarRepository;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.UserHabit.UserHabitService;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@AllArgsConstructor
public class CalendarServiceImpl implements CalendarService {
    private final UserHabitService userHabitService;
    private final CalendarRepository calendarRepository;

    @Override
    public Map<LocalDate, String> getCompletionData(UserHabit habit, YearMonth yearMonth) {
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();
        LocalDate today = LocalDate.now();

        Map<LocalDate, Integer> realData = calendarRepository.getCompletionDataForPeriod(
                habit.getId(), startDate, endDate);

        return createCalendarData(yearMonth, realData, habit.getTargetValue(), today);
    }

    @Override
    public int getCompletedDays(UserHabit habit, YearMonth yearMonth) {
        return calendarRepository.getCompletedDaysCount(
                habit.getId(),
                yearMonth.atDay(1),
                yearMonth.atEndOfMonth()
        );
    }

    @Override
    public Optional<UserHabit> getSelectedHabit(String habitIdParam, List<UserHabit> userHabits) {
        Optional<UserHabit> habitFromParam = findHabitByIdParam(habitIdParam);
        if (habitFromParam.isPresent()) {
            return habitFromParam;
        }

        return getFirstHabit(userHabits);
    }

    private Optional<UserHabit> findHabitByIdParam(String habitIdParam) {
        if (habitIdParam == null || habitIdParam.trim().isEmpty()) {
            return Optional.empty();
        }

        try {
            Long habitId = Long.parseLong(habitIdParam.trim());
            return userHabitService.getUserHabitByHabitId(habitId);
        } catch (NumberFormatException e) {
            System.err.println("Invalid habit ID parameter: " + habitIdParam);
            return Optional.empty();
        }
    }
    private Optional<UserHabit> getFirstHabit(List<UserHabit> userHabits) {
        return userHabits.isEmpty() ? Optional.empty() : Optional.of(userHabits.get(0));
    }

    private Map<LocalDate, String> createCalendarData(YearMonth yearMonth, Map<LocalDate, Integer> realData, int targetValue, LocalDate today) {

        Map<LocalDate, String> calendarData = new HashMap<>();

        for (int day = 1; day <= yearMonth.lengthOfMonth(); day++) {
            LocalDate date = yearMonth.atDay(day);
            String status = calculateDateStatus(date, realData.get(date), targetValue, today);
            calendarData.put(date, status);
        }

        return calendarData;
    }
    private String calculateDateStatus(LocalDate date, Integer completedValue, int targetValue, LocalDate today) {
        if (date.isAfter(today)) return "future";
        if (completedValue == null) return date.equals(today) ? "current" : "missed";

        if (completedValue >= targetValue) return "completed";
        if (completedValue > 0) return "partial";
        return "missed";
    }
}