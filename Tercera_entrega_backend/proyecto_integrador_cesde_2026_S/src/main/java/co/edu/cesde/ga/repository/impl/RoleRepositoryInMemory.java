package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Role;
import co.edu.cesde.ga.repository.RoleRepository;

import java.util.*;

public class RoleRepositoryInMemory implements RoleRepository {

    private final List<Role> storage = new ArrayList<>();

    @Override
    public Role save(Role role) {
        storage.add(role);
        return role;
    }

    @Override
    public Optional<Role> findById(Long id) {
        return storage.stream()
                .filter(r -> r.getRoleId().equals(id))
                .findFirst();
    }

    @Override
    public List<Role> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public Role update(Role updated) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getRoleId().equals(updated.getRoleId())) {
                storage.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.removeIf(r -> r.getRoleId().equals(id));
    }

    @Override
    public boolean existsByName(String name) {
        return storage.stream()
                .anyMatch(r -> r.getName() != null && r.getName().equals(name));
    }
}
