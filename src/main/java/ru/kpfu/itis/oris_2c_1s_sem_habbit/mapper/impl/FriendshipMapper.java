package ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.impl;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Friendship;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.enums.FriendshipStatus;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class FriendshipMapper implements RowMapper<Friendship> {


    @Override
    public Friendship mapRow(ResultSet rs) throws SQLException {
        // отправитель
        User user1 = User.builder()
                .id(rs.getLong("user_id"))
                .username(rs.getString("user_username"))
                .build();

        // получатель
        User user2 = User.builder()
                .id(rs.getLong("friend_id"))
                .username(rs.getString("friend_username"))
                .build();

        return Friendship.builder()
                .id(rs.getLong("id"))
                .user1(user1)
                .user2(user2)
                .status(FriendshipStatus.valueOf(rs.getString("status")))
                .createdAt(rs.getObject("created_at", LocalDateTime.class))
                .build();
    }
}