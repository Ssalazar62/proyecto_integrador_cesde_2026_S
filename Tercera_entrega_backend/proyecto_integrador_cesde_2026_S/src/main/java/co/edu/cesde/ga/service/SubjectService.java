package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.EntityNotFoundException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.Subject;
import co.edu.cesde.ga.repository.SubjectRepository;

import java.util.List;

public class SubjectService {

    private final SubjectRepository repository;

    public SubjectService(SubjectRepository repository) {
        this.repository = repository;
    }

    public Subject create(Subject subject) {
        validate(subject);
        if (repository.existsByCode(subject.getCode())) {
            throw new DuplicateEntityException("Materia", "código", subject.getCode());
        }
        return repository.save(subject);
    }

    public Subject findById(Long id) {
        if (id == null || id <= 0) throw new ValidationException("id", "debe ser un número positivo.");
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Materia", id));
    }

    public List<Subject> findAll() { return repository.findAll(); }

    public Subject update(Subject subject) {
        validate(subject);
        if (subject.getSubjectId() == null) throw new ValidationException("subjectId", "no puede ser nulo para actualizar.");
        findById(subject.getSubjectId());
        return repository.update(subject);
    }

    public boolean delete(Long id) {
        findById(id);
        return repository.deleteById(id);
    }

    private void validate(Subject s) {
        if (s == null) throw new ValidationException("El objeto Materia no puede ser nulo.");
        if (isBlank(s.getCode())) throw new ValidationException("code", "el código no puede estar vacío.");
        if (isBlank(s.getName())) throw new ValidationException("name", "el nombre no puede estar vacío.");
        if (s.getCredits() <= 0)  throw new ValidationException("credits", "los créditos deben ser mayor que 0.");
        if (s.getProgramId() == null || s.getProgramId() <= 0) throw new ValidationException("programId", "debe ser un número positivo.");
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
}
