package ru.kpfu.itis.oris_2c_1s_sem_habbit.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.enums.FriendshipStatus;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Friendship {
    private Long id;
    private User user1;
    private User user2;
    private FriendshipStatus status;
    private LocalDateTime createdAt;
}