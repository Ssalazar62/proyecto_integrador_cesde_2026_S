package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Role;
import co.edu.cesde.ga.repository.RoleRepository;

import java.util.ArrayList;
import java.util.List;

public class RoleRepositoryInMemory implements RoleRepository {

    private final List<Role> roles;
    private Long nextRoleId = 1L;

    public RoleRepositoryInMemory() {
        roles = new ArrayList<>();
    }

    public Role create(Role role) {
        role.setRoleId(nextRoleId++);
        roles.add(role);
        return role;
    }

    public Role findById(Long id) {
        return roles.stream().filter(r -> r.getRoleId().equals(id)).findFirst().orElse(null);
    }

    public List<Role> findAll() {
        return roles;
    }

    public void deleteById(Long id) {
        roles.removeIf(r -> r.getRoleId().equals(id));
    }
}
