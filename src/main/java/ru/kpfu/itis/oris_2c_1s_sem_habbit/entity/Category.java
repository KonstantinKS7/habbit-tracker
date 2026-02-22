package ru.kpfu.itis.oris_2c_1s_sem_habbit.entity;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Category {
    private Long id;
    private String name;
    private String description;
}
