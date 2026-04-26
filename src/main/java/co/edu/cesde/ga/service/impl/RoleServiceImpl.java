package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.Role;
import co.edu.cesde.ga.repository.RoleRepository;
import co.edu.cesde.ga.service.RoleService;

import java.util.List;

public class RoleServiceImpl implements RoleService {

    private final RoleRepository repository;

    public RoleServiceImpl(RoleRepository repository) {
        this.repository = repository;
    }

    @Override
    public Role create(Role role) {
        return repository.create(role);
    }

    @Override
    public Role getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Role> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}

