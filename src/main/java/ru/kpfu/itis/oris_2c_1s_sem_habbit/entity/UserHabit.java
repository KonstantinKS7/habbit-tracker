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
public class UserHabit {
    private Long id;
    private User user;
    private Habit habit;
    private String customName;
    private String description;
    private Integer targetValue;
    private String targetUnit;
    private LocalDate startDate;
    private boolean active;
    private LocalDateTime createdAt;
}
