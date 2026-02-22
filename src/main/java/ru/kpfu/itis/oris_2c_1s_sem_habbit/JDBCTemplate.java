package ru.kpfu.itis.oris_2c_1s_sem_habbit;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.RowMapper;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

@AllArgsConstructor
public class JDBCTemplate {
    private DataSource dataSource;


    public <T> List<T> execute(String sql, RowMapper<T> rowMapper, Object... objects) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            for (int i = 0; i < objects.length; i++) {
                preparedStatement.setObject(i + 1, objects[i]);
            }
            ResultSet resultSet = preparedStatement.executeQuery();

            List<T> list = new ArrayList<>();

            while (resultSet.next()) {
                list.add(rowMapper.mapRow(resultSet));
            }
            return list;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public <T> Optional<T> executeOptional(String sql, RowMapper<T> rowMapper, Object... objects) {
        List<T> list = execute(sql, rowMapper, objects);
        if (list.isEmpty()) {
            return Optional.empty();
        }
        if (list.size() == 1) {
            return Optional.of(list.get(0));
        }
        return Optional.empty();
    }

    public boolean executeUpdate(String sql, Object... objects) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            for (int i = 0; i < objects.length; i++) {
                preparedStatement.setObject(i + 1, objects[i]);
            }
            int countRows = preparedStatement.executeUpdate();
            return countRows >= 1;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public Integer queryForInt(String sql, Object... params) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                preparedStatement.setObject(i + 1, params[i]);
            }

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1);
                } else {
                    return 0;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error executing query: " + sql, e);
        }
    }

    public Map<LocalDate, Integer> queryForDateIntMap(String sql, Object... params) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            for (int i = 0; i < params.length; i++) {
                preparedStatement.setObject(i + 1, params[i]);
            }

            ResultSet resultSet = preparedStatement.executeQuery();
            Map<LocalDate, Integer> resultMap = new HashMap<>();

            while (resultSet.next()) {
                LocalDate date = resultSet.getDate(1).toLocalDate();
                int value = resultSet.getInt(2);
                resultMap.put(date, value);
            }

            return resultMap;

        } catch (SQLException e) {
            throw new RuntimeException("Error executing query: " + sql, e);
        }
    }

}

