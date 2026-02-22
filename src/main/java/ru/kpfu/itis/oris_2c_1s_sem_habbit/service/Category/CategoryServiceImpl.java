package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Category;

import lombok.AllArgsConstructor;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Category;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.Category.CategoryRepository;

import java.util.List;
import java.util.Optional;


@AllArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.getAll();
    }

    @Override
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.getById(id);
    }
}
