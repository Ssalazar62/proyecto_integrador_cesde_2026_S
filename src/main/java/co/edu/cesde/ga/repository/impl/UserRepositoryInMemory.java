package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.User;
import co.edu.cesde.ga.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;

public class UserRepositoryInMemory implements UserRepository {

    private final List<User> users;
    private Long nextUserId;

    public UserRepositoryInMemory() {
        this.users = new ArrayList<>();
        this.nextUserId = 1L;
    }

    @Override
    public User create(User user) {
        if (findByUsername(user.getUsername()) != null) {
            return null;
        }
        user.setUserId(nextUserId++);
        users.add(user);
        return user;
    }

    @Override
    public User findById(Long id) {
        return users.stream()
                .filter(u -> u.getUserId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public User findByUsername(String username) {
        return users.stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<User> findAll() {
        return users;
    }

    @Override
    public void deleteById(Long id) {
        users.removeIf(u -> u.getUserId().equals(id));
    }
}
