package ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.impl;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Category;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Habit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class HabitRowMapper implements RowMapper<Habit> {
    @Override
    public Habit mapRow(ResultSet rs) throws SQLException {
        Category category = Category.builder()
                .id(rs.getLong("category_id"))
                .build();

        return Habit.builder()
                .id(rs.getLong("id"))
                .name(rs.getString("name"))
                .description(rs.getString("description"))
                .targetValue(rs.getInt("target_value"))
                .category(category)
                .build();
    }
}
