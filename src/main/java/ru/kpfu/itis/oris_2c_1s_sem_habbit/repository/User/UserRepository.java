package ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.User;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Long> {
    boolean save(User user);

    Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);

    boolean updateSessionId(Long id, String sessionId);

    Optional<User> findBySessionId(String sessionId);


    int getTotalCount();
}
