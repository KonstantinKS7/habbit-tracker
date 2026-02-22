package ru.kpfu.itis.oris_2c_1s_sem_habbit.enums;

public enum FriendshipStatus {
    PENDING,    // Запрос отправлен и ожидает подтверждения
    ACCEPTED,   // Запрос принят, пользователи теперь друзья
    REJECTED,   // Запрос отклонен
    BLOCKED     // Пользователь заблокирован (опционально)
}
