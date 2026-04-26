package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.UserRole;
import co.edu.cesde.ga.repository.UserRoleRepository;
import co.edu.cesde.ga.service.UserRoleService;

import java.util.List;

public class UserRoleServiceImpl implements UserRoleService {

    private final UserRoleRepository repository;

    public UserRoleServiceImpl(UserRoleRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserRole create(UserRole userRole) {
        return repository.create(userRole);
    }

    @Override
    public UserRole getById(Long userId, Long roleId) {
        return repository.findById(userId, roleId);
    }

    @Override
    public List<UserRole> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long userId, Long roleId) {
        repository.delete(userId, roleId);
    }
}

