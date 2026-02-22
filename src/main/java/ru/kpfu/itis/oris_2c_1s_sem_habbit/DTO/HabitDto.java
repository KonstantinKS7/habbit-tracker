package ru.kpfu.itis.oris_2c_1s_sem_habbit.DTO;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HabitDto {
    private Long habitId;
    private String customName;
    private String description;
    private Long categoryId;
    private Integer targetValue;
}
