package ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.impl;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Category;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.RowMapper;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Category.CategoryService;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CategoryMapper implements RowMapper<Category> {


    @Override
    public Category mapRow(ResultSet rs) throws SQLException {
        return Category.builder()
                .id(rs.getLong("id"))
                .name(rs.getString("name"))
                .description(rs.getString("description"))
                .build();
    }
}
