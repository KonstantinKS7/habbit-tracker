package ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface RowMapper<T> {
    public T mapRow(ResultSet rs) throws SQLException;
}
