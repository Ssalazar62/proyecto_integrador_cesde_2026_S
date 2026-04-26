package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.Program;
import co.edu.cesde.ga.repository.ProgramRepository;
import co.edu.cesde.ga.service.ProgramService;

import java.util.List;

public class ProgramServiceImpl implements ProgramService {

    private final ProgramRepository repository;

    public ProgramServiceImpl(ProgramRepository repository) {
        this.repository = repository;
    }

    @Override
    public Program create(Program program) {
        return repository.create(program);
    }

    @Override
    public Program getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Program> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
