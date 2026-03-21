package org.example.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.UserMapper;
import org.example.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;

    /**
     * Create a new user
     */

    @Transactional
    public User createUser(User user) {
        // Set default values
        if (user.getStatus() == null) {
            user.setStatus(1); // Active by default
        }
        if (user.getRole() == null) {
            user.setRole("USER"); // Default role
        }
        if (user.getEnabled() == null) {
            user.setEnabled(true);
        }
        LocalDateTime now = LocalDateTime.now();
        user.setCreatedAt(now);
        user.setUpdatedAt(now);

        userMapper.insert(user);
        log.info("Created user with id: {}", user.getId());
        return user;
    }

    /**
     * Update user information
     */
    @Transactional
    public User updateUser(User user) {
        Optional<User> existingUser = userMapper.selectById(user.getId());
        if (existingUser.isEmpty()) {
            throw new RuntimeException("User not found with id: " + user.getId());
        }

        user.setUpdatedAt(LocalDateTime.now());
        userMapper.update(user);
        log.info("Updated user with id: {}", user.getId());
        return user;
    }

    /**
     * Delete user by id
     */
    @Transactional
    public boolean deleteUser(Long id) {
        int affectedRows = userMapper.deleteById(id);
        log.info("Deleted user with id: {}, affected rows: {}", id, affectedRows);
        return affectedRows > 0;
    }

    /**
     * Get user by id
     */
    public Optional<User> getUserById(Long id) {
        return userMapper.selectById(id);
    }

    /**
     * Get user by username
     */
    public Optional<User> getUserByUsername(String username) {
        return userMapper.selectByUsername(username);
    }

    /**
     * Get user by email
     */
    public Optional<User> getUserByEmail(String email) {
        return userMapper.selectByEmail(email);
    }

    /**
     * Get all users
     */
    public List<User> getAllUsers() {
        return userMapper.selectAll();
    }

    /**
     * Search users with conditions
     */
    public List<User> searchUsers(Map<String, Object> condition) {
        return userMapper.selectByCondition(condition);
    }

    /**
     * Check if username exists
     */
    public boolean usernameExists(String username) {
        return userMapper.existsByUsername(username);
    }

    /**
     * Check if email exists
     */
    public boolean emailExists(String email) {
        return userMapper.existsByEmail(email);
    }

    /**
     * Update user status
     */
    @Transactional
    public boolean updateUserStatus(Long id, Integer status) {
        int affectedRows = userMapper.updateStatus(id, status);
        return affectedRows > 0;
    }

    /**
     * Count users by role
     */
    public int countUsersByRole(String role) {
        return userMapper.countByRole(role);
    }

    /**
     * Batch create users
     */
    @Transactional
    public int batchCreateUsers(List<User> users) {
        if (users == null || users.isEmpty()) {
            return 0;
        }

        LocalDateTime now = LocalDateTime.now();
        for (User user : users) {
            if (user.getStatus() == null) {
                user.setStatus(1);
            }
            if (user.getRole() == null) {
                user.setRole("USER");
            }
            if (user.getEnabled() == null) {
                user.setEnabled(true);
            }
            user.setCreatedAt(now);
            user.setUpdatedAt(now);
        }

        return userMapper.batchInsert(users);
    }
}