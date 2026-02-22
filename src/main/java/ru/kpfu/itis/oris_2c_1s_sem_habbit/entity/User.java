package ru.kpfu.itis.oris_2c_1s_sem_habbit.entity;

import lombok.*;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.enums.Role;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    private Long id;
    private String username;
    private String email;
    private String sessionId;
    private String passwordHash;
    private Role role;
    private LocalDateTime createdAt;
}
