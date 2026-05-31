package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.EntityNotFoundException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.Program;
import co.edu.cesde.ga.repository.ProgramRepository;

import java.util.List;

public class ProgramService {

    private final ProgramRepository repository;

    public ProgramService(ProgramRepository repository) {
        this.repository = repository;
    }

    public Program create(Program program) {
        validate(program);
        if (repository.existsByCode(program.getCode())) {
            throw new DuplicateEntityException("Programa", "código", program.getCode());
        }
        return repository.save(program);
    }

    public Program findById(Long id) {
        if (id == null || id <= 0) throw new ValidationException("id", "debe ser un número positivo.");
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Programa", id));
    }

    public List<Program> findAll() { return repository.findAll(); }

    public Program update(Program program) {
        validate(program);
        if (program.getProgramId() == null) throw new ValidationException("programId", "no puede ser nulo para actualizar.");
        findById(program.getProgramId());
        return repository.update(program);
    }

    public boolean delete(Long id) {
        findById(id);
        return repository.deleteById(id);
    }

    private void validate(Program p) {
        if (p == null) throw new ValidationException("El objeto Programa no puede ser nulo.");
        if (isBlank(p.getCode())) throw new ValidationException("code", "el código no puede estar vacío.");
        if (isBlank(p.getName())) throw new ValidationException("name", "el nombre no puede estar vacío.");
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
}
