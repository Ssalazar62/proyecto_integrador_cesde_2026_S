package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.User;
import co.edu.cesde.ga.repository.UserRepository;
import co.edu.cesde.ga.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {

    private final UserRepository repository;

    public UserServiceImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public User create(User user) {
        return repository.create(user);
    }

    @Override
    public User getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<User> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
