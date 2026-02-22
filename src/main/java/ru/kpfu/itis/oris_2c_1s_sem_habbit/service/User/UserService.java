package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.User;

import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(String username, String email, String password);

    Optional<User> getUserByEmail(String email);

    Optional<User> authenticate(String email, String password);

    Optional<User> getUserBySessionId(String sessionId);

    void updateSessionId(Long id, String sessionId);

    boolean isEmailExist(String email);

    boolean isUsernameExist(String username);

    Optional<User> getUserByUsername(String username);

    Optional<User> getUserById(Long userId);

    List<User> getAllUsers();
    boolean toggleUserRole(Long userId);
    boolean deleteUser(Long userId);
    int getTotalUsersCount();
}
