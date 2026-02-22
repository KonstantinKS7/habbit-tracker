package ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.impl;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.enums.Role;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class UserRowMapper implements RowMapper<User> {
    @Override
    public User mapRow(ResultSet rs) throws SQLException {
        return User.builder()
                .id(rs.getLong("id"))
                .username(rs.getString("username"))
                .email(rs.getString("email"))
                .passwordHash(rs.getString("password_hash"))
                .sessionId(rs.getString("session_id"))
                .role(Role.valueOf(rs.getString("role")))
                .createdAt(LocalDateTime.now())
                .build();
    }
}
