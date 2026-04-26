package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Group;
import co.edu.cesde.ga.repository.GroupRepository;

import java.util.ArrayList;
import java.util.List;

public class GroupRepositoryInMemory implements GroupRepository {

    private final List<Group> groups;
    private Long nextGroupId;

    public GroupRepositoryInMemory() {
        this.groups = new ArrayList<>();
        this.nextGroupId = 1L;
    }

    @Override
    public Group create(Group group) {
        if (findByCode(group.getCode()) != null) {
            return null;
        }
        group.setGroupId(nextGroupId++);
        groups.add(group);
        return group;
    }

    @Override
    public Group findById(Long id) {
        return groups.stream()
                .filter(g -> g.getGroupId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Group findByCode(String code) {
        return groups.stream()
                .filter(g -> g.getCode().equals(code))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Group> findAll() {
        return groups;
    }

    @Override
    public void deleteById(Long id) {
        groups.removeIf(g -> g.getGroupId().equals(id));
    }
}
