package ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.impl;


import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Habit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.UserHabit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class UserHabitRowMapper implements RowMapper<UserHabit> {

    @Override
    public UserHabit mapRow(ResultSet rs) throws SQLException {
        User user = User.builder()
                .id(rs.getLong("user_id"))
                .build();

        Habit habit = Habit.builder()
                .id(rs.getLong("habit_id"))
                .build();

        return UserHabit.builder()
                .id(rs.getLong("id"))
                .user(user)
                .habit(habit)
                .customName(rs.getString("custom_name"))
                .description(rs.getString("description"))
                .targetValue(rs.getInt("target_value"))
                .startDate(rs.getObject("start_date", LocalDate.class))
                .active(rs.getBoolean("is_active"))
                .createdAt(rs.getObject("created_at", LocalDateTime.class))
                .build();
    }
}
