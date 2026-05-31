package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.EntityNotFoundException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.Teacher;
import co.edu.cesde.ga.repository.TeacherRepository;

import java.util.List;

public class TeacherService {

    private final TeacherRepository repository;

    public TeacherService(TeacherRepository repository) {
        this.repository = repository;
    }

    public Teacher create(Teacher teacher) {
        validate(teacher);
        if (repository.existsByDocumentNumber(teacher.getDocumentNumber())) {
            throw new DuplicateEntityException("Docente", "número de documento", teacher.getDocumentNumber());
        }
        return repository.save(teacher);
    }

    public Teacher findById(Long id) {
        if (id == null || id <= 0) throw new ValidationException("id", "debe ser un número positivo.");
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Docente", id));
    }

    public List<Teacher> findAll() { return repository.findAll(); }

    public Teacher update(Teacher teacher) {
        validate(teacher);
        if (teacher.getUserID() == null) throw new ValidationException("userID", "no puede ser nulo para actualizar.");
        findById(teacher.getUserID());
        return repository.update(teacher);
    }

    public boolean delete(Long id) {
        findById(id);
        return repository.deleteById(id);
    }

    private void validate(Teacher t) {
        if (t == null) throw new ValidationException("El objeto Docente no puede ser nulo.");
        if (isBlank(t.getFirstName())) throw new ValidationException("firstName", "el nombre no puede estar vacío.");
        if (isBlank(t.getLastName()))  throw new ValidationException("lastName",  "el apellido no puede estar vacío.");
        if (isBlank(t.getDocumentNumber())) throw new ValidationException("documentNumber", "el número de documento no puede estar vacío.");
        if (!t.getDocumentNumber().matches("\\d{6,15}")) throw new ValidationException("documentNumber", "debe contener solo dígitos (6-15).");
        if (isBlank(t.getCode())) throw new ValidationException("code", "el código no puede estar vacío.");
        if (t.getStatus() == null) throw new ValidationException("status", "el estado no puede ser nulo.");
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
}
