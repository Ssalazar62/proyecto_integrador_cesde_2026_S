package co.edu.cesde.ga.repository.impl;

import java.util.List;
import co.edu.cesde.ga.models.UserRole;
import co.edu.cesde.ga.repository.UserRoleRepository;
import java.util.ArrayList;

public class UserRoleRepositoryInMemory implements UserRoleRepository {

    private final List<UserRole> userRoles;

    public UserRoleRepositoryInMemory() {
        this.userRoles = new ArrayList<>();
    }

    @Override
    public UserRole create(UserRole userRole) {
        userRoles.add(userRole);
        return userRole;
    }

    @Override
    public UserRole findById(Long userId, Long roleId) {
        return userRoles.stream()
                .filter(ur -> ur.getUserId().equals(userId)
                        && ur.getRoleId().equals(roleId))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<UserRole> findAll() {
        return userRoles;
    }

    @Override
    public void delete(Long userId, Long roleId) {
        userRoles.removeIf(ur ->
                ur.getUserId().equals(userId) &&
                        ur.getRoleId().equals(roleId)
        );
    }
}



