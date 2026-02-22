package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.Category;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    List<Category> getAllCategories();
    Optional<Category> getCategoryById(Long id);

}
