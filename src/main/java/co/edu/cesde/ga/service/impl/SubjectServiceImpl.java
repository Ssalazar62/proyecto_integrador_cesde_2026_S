package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.Subject;
import co.edu.cesde.ga.repository.SubjectRepository;
import co.edu.cesde.ga.service.SubjectService;

import java.util.List;

public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository repository;

    public SubjectServiceImpl(SubjectRepository repository) {
        this.repository = repository;
    }

    @Override
    public Subject create(Subject subject) {
        return repository.create(subject);
    }

    @Override
    public Subject getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Subject> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
