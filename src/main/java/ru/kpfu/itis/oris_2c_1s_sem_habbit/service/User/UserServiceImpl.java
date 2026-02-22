package ru.kpfu.itis.oris_2c_1s_sem_habbit.service.User;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.entity.User;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.enums.Role;
import ru.kpfu.itis.oris_2c_1s_sem_habbit.repository.User.UserRepository;

import java.util.List;
import java.util.Optional;

@NoArgsConstructor
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public User createUser(String username, String email, String password) {

        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }

        User user = User.builder()
                .username(username)
                .email(email)
                .passwordHash(encryptPassword(password))
                .role(Role.USER)
                .build();

        boolean saved = userRepository.save(user);

        if (!saved) {
            throw new RuntimeException("Failed to save user");
        }
        return user;
    }

    @Override
    public void updateSessionId(Long id, String sessionId) {
        userRepository.updateSessionId(id, sessionId);
    }

    @Override
    public boolean isEmailExist(String email) {
        return userRepository.findByEmail(email).isPresent();
    }

    @Override
    public boolean isUsernameExist(String username) {
        return userRepository.findByUsername(username).isPresent();
    }


    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public Optional<User> authenticate(String email, String password) {
        return userRepository.findByEmail(email)
                .filter(user -> passwordEncoder.matches(password, user.getPasswordHash()));
    }

    @Override
    public Optional<User> getUserBySessionId(String sessionId) {
        return userRepository.findBySessionId(sessionId);
    }

    @Override
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public Optional<User> getUserById(Long userId) {
        return userRepository.getById(userId);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.getAll();
    }

    @Override
    public boolean toggleUserRole(Long userId) {
        Optional<User> userOpt = userRepository.getById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            Role newRole = user.getRole() == Role.USER ? Role.ADMIN : Role.USER;
            user.setRole(newRole);
            return userRepository.update(user);
        }
        return false;
    }

    @Override
    public boolean deleteUser(Long userId) {
        return userRepository.delete(userId);
    }

    @Override
    public int getTotalUsersCount() {
        return userRepository.getTotalCount();
    }

    private String encryptPassword(String password) {
        return passwordEncoder.encode(password);
    }
}
