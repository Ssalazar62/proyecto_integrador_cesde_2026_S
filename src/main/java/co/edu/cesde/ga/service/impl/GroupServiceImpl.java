package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.Group;
import co.edu.cesde.ga.repository.GroupRepository;
import co.edu.cesde.ga.service.GroupService;

import java.util.List;

public class GroupServiceImpl implements GroupService {

    private final GroupRepository repository;

    public GroupServiceImpl(GroupRepository repository) {
        this.repository = repository;
    }

    @Override
    public Group create(Group group) {
        return repository.create(group);
    }

    @Override
    public Group getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Group> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
