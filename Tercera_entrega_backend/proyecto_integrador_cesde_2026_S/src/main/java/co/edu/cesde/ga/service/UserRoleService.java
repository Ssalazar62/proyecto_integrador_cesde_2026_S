package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.UserRole;
import co.edu.cesde.ga.repository.UserRoleRepository;

import java.util.List;

public class UserRoleService {

    private final UserRoleRepository repository;

    public UserRoleService(UserRoleRepository repository) {
        this.repository = repository;
    }

    public UserRole assign(UserRole userRole) {
        validate(userRole);
        if (repository.existsByUserIdAndRoleId(userRole.getUserId(), userRole.getRoleId())) {
            throw new DuplicateEntityException("El usuario ya tiene asignado este rol.");
        }
        return repository.save(userRole);
    }

    public List<UserRole> findAll() { return repository.findAll(); }

    public boolean revoke(Long userId, Long roleId) {
        if (userId == null || userId <= 0) throw new ValidationException("userId", "debe ser un número positivo.");
        if (roleId == null || roleId <= 0) throw new ValidationException("roleId", "debe ser un número positivo.");
        return repository.deleteByUserIdAndRoleId(userId, roleId);
    }

    private void validate(UserRole ur) {
        if (ur == null) throw new ValidationException("El objeto UserRole no puede ser nulo.");
        if (ur.getUserId() == null || ur.getUserId() <= 0) throw new ValidationException("userId", "debe ser un número positivo.");
        if (ur.getRoleId() == null || ur.getRoleId() <= 0) throw new ValidationException("roleId", "debe ser un número positivo.");
    }
}
