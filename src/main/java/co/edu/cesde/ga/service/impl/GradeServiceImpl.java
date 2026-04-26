package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.Grade;
import co.edu.cesde.ga.repository.GradeRepository;
import co.edu.cesde.ga.service.GradeService;

import java.util.List;

public class GradeServiceImpl implements GradeService {

    private final GradeRepository repository;

    public GradeServiceImpl(GradeRepository repository) {
        this.repository = repository;
    }

    @Override
    public Grade create(Grade grade) {
        return repository.create(grade);
    }

    @Override
    public Grade getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Grade> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
