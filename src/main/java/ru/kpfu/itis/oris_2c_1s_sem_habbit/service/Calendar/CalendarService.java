package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Calendar;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.UserHabit;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface CalendarService {
    int getCompletedDays(UserHabit habit, YearMonth yearMonth);

    Optional<UserHabit> getSelectedHabit(String habitIdParam, List<UserHabit> userHabits);

    Map<LocalDate, String> getCompletionData(UserHabit habit, YearMonth yearMonth);

}
