package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.UserRole;
import co.edu.cesde.ga.repository.UserRoleRepository;

import java.util.*;

public class UserRoleRepositoryInMemory implements UserRoleRepository {

    private final List<UserRole> storage = new ArrayList<>();

    @Override
    public UserRole save(UserRole userRole) {
        storage.add(userRole);
        return userRole;
    }

    @Override
    public List<UserRole> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public boolean deleteByUserIdAndRoleId(Long userId, Long roleId) {
        return storage.removeIf(ur -> ur.getUserId().equals(userId)
                && ur.getRoleId().equals(roleId));
    }

    @Override
    public boolean existsByUserIdAndRoleId(Long userId, Long roleId) {
        return storage.stream()
                .anyMatch(ur -> ur.getUserId().equals(userId)
                        && ur.getRoleId().equals(roleId));
    }
}
