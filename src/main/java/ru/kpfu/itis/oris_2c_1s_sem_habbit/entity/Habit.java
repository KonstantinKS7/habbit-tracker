package ru.kpfu.itis.oris_2c_1s_sem_habbit.entity;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Habit {
    private Long id;
    private String name;
    private String description;
    private Integer targetValue;
    private String targetUnit;
    private Category category;
}
