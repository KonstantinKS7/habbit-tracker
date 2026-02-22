package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<T, ID> {

    List<T> getAll();

    Optional<T> getById(ID id);

    boolean update(T type);

    boolean delete(ID id);

    boolean save(T entity);

}

