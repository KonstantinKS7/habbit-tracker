package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Category;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.JDBCTemplate;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Category;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.mapper.impl.CategoryMapper;

import java.util.List;
import java.util.Optional;


@AllArgsConstructor
public class CategoryRepositoryImpl implements CategoryRepository {
    private JDBCTemplate jdbcTemplate;
    private CategoryMapper categoryMapper;

    //language=SQL
    private final String SQL_GET_ALL_CATEGORIES = "select * from categories";
    //language=SQL
    private final String SQL_GET_CATEGORIES_BY_ID = "select * from categories where id = ?";


    @Override
    public List<Category> getAll() {
        return jdbcTemplate.execute(SQL_GET_ALL_CATEGORIES, categoryMapper);
    }

    @Override
    public Optional<Category> getById(Long id) {
        return jdbcTemplate.executeOptional(SQL_GET_CATEGORIES_BY_ID, categoryMapper, id);
    }


    @Override
    public boolean update(Category type) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public boolean delete(Long id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public boolean save(Category entity) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
