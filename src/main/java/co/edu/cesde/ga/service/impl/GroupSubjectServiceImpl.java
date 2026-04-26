package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.GroupSubject;
import co.edu.cesde.ga.repository.GroupSubjectRepository;
import co.edu.cesde.ga.service.GroupSubjectService;

import java.util.List;

public class GroupSubjectServiceImpl implements GroupSubjectService {

    private final GroupSubjectRepository repository;

    public GroupSubjectServiceImpl(GroupSubjectRepository repository) {
        this.repository = repository;
    }

    @Override
    public GroupSubject create(GroupSubject groupSubject) {
        return repository.create(groupSubject);
    }

    @Override
    public GroupSubject getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<GroupSubject> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
