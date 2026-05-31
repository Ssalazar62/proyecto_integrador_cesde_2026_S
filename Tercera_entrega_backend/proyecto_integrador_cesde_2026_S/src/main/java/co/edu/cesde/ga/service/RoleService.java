package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.EntityNotFoundException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.Role;
import co.edu.cesde.ga.repository.RoleRepository;

import java.util.List;

public class RoleService {

    private final RoleRepository repository;

    public RoleService(RoleRepository repository) {
        this.repository = repository;
    }

    public Role create(Role role) {
        validate(role);
        if (repository.existsByName(role.getName())) {
            throw new DuplicateEntityException("Rol", "nombre", role.getName());
        }
        return repository.save(role);
    }

    public Role findById(Long id) {
        if (id == null || id <= 0) throw new ValidationException("id", "debe ser un número positivo.");
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Rol", id));
    }

    public List<Role> findAll() { return repository.findAll(); }

    public Role update(Role role) {
        validate(role);
        if (role.getRoleId() == null) throw new ValidationException("roleId", "no puede ser nulo para actualizar.");
        findById(role.getRoleId());
        return repository.update(role);
    }

    public boolean delete(Long id) {
        findById(id);
        return repository.deleteById(id);
    }

    private void validate(Role r) {
        if (r == null) throw new ValidationException("El objeto Rol no puede ser nulo.");
        if (isBlank(r.getName())) throw new ValidationException("name", "el nombre del rol no puede estar vacío.");
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
}
