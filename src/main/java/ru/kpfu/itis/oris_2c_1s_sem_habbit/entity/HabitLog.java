package ru.kpfu.itis.oris_2c_1s_sem_habbit.entity;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HabitLog {
    private Long id;
    private UserHabit userHabits;
    private LocalDate logDate;
    private BigDecimal completedValue;
    private String notes;
    private LocalDateTime loggedAt;
}
