package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.habit;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.JDBCTemplate;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Habit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.UserHabit;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.RowMapper;

import java.util.List;
import java.util.Optional;


@AllArgsConstructor
public class HabitRepositoryImpl implements HabitRepository {
    private JDBCTemplate jdbcTemplate;
    private RowMapper<Habit> habitRowMapper;

    //language=SQL
    private static final String SQL_FIND_ALL = "SELECT h.*, c.id as category_id, c.name as category_name, c.description as category_description " +
                    "FROM habits h LEFT JOIN categories c ON h.category_id = c.id";
    //language=SQL
    private static final String SQL_FIND_BY_CATEGORY = SQL_FIND_ALL + " WHERE h.category_id = ?";
    //language=SQL
    private static final String SQL_FIND_BY_ID = SQL_FIND_ALL + " WHERE h.id = ?";

    @Override
    public List<Habit> findByCategoryId(Long categoryId) {
        return jdbcTemplate.execute(SQL_FIND_BY_CATEGORY, habitRowMapper, categoryId);
    }

    @Override
    public Optional<Habit> findById(Long id) {
        return jdbcTemplate.executeOptional(SQL_FIND_BY_ID, habitRowMapper, id);
    }

    @Override
    public List<Habit> getAll() {
        return jdbcTemplate.execute(SQL_FIND_ALL, habitRowMapper);
    }


    @Override
    public Optional<Habit> getById(Long aLong) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public boolean update(Habit habit) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public boolean delete(Long id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public boolean save(Habit habit) {
        throw new UnsupportedOperationException("Not implemented yet");
    }


}
