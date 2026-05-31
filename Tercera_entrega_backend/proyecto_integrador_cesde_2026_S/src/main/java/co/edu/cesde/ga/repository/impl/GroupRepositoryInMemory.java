package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Group;
import co.edu.cesde.ga.repository.GroupRepository;

import java.util.*;

public class GroupRepositoryInMemory implements GroupRepository {

    private final List<Group> storage = new ArrayList<>();

    @Override
    public Group save(Group group) {
        storage.add(group);
        return group;
    }

    @Override
    public Optional<Group> findById(Long id) {
        return storage.stream()
                .filter(g -> g.getGroupId().equals(id))
                .findFirst();
    }

    @Override
    public List<Group> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public Group update(Group updated) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getGroupId().equals(updated.getGroupId())) {
                storage.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.removeIf(g -> g.getGroupId().equals(id));
    }

    @Override
    public boolean existsByCode(String code) {
        return storage.stream()
                .anyMatch(g -> g.getCode() != null && g.getCode().equals(code));
    }
}
