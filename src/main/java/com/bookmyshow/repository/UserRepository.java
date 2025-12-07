package com.bookmyshow.repository;

import com.bookmyshow.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UserRepository {

    private final Map<Long, User> userStorage = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public User save(User user) {
        if (user.getUserId() == null) {
            user.setUserId(idCounter.getAndIncrement());
        }
        userStorage.put(user.getUserId(), user);
        return user;
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(userStorage.get(id));
    }

    public Optional<User> findByEmail(String email) {
        return userStorage.values().stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst();
    }

    public List<User> findAll() {
        return new ArrayList<>(userStorage.values());
    }

    public void deleteById(Long id) {
        userStorage.remove(id);
    }

    public boolean existsByEmail(String email) {
        return userStorage.values().stream()
                .anyMatch(user -> user.getEmail().equals(email));
    }
}
