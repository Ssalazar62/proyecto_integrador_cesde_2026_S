package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.User;
import co.edu.cesde.ga.repository.UserRepository;

import java.util.*;

public class UserRepositoryInMemory implements UserRepository {

    private final List<User> storage = new ArrayList<>();

    @Override
    public User save(User user) {
        storage.add(user);
        return user;
    }

    @Override
    public Optional<User> findById(Long id) {
        return storage.stream()
                .filter(u -> u.getUserId().equals(id))
                .findFirst();
    }

    @Override
    public List<User> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public User update(User updated) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getUserId().equals(updated.getUserId())) {
                storage.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.removeIf(u -> u.getUserId().equals(id));
    }

    @Override
    public boolean existsByUsername(String username) {
        return storage.stream()
                .anyMatch(u -> u.getUsername() != null && u.getUsername().equals(username));
    }

    @Override
    public boolean existsByEmail(String email) {
        return storage.stream()
                .anyMatch(u -> u.getEmail() != null && u.getEmail().equals(email));
    }
}
