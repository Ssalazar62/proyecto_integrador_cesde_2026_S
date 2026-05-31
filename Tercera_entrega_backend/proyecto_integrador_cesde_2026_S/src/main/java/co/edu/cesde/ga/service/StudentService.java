package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.EntityNotFoundException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.Student;
import co.edu.cesde.ga.repository.StudentRepository;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student create(Student student) {
        validate(student);
        if (repository.existsByDocumentNumber(student.getDocumentNumber())) {
            throw new DuplicateEntityException("Estudiante", "número de documento", student.getDocumentNumber());
        }
        return repository.save(student);
    }

    public Student findById(Long id) {
        if (id == null || id <= 0) throw new ValidationException("id", "debe ser un número positivo.");
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Estudiante", id));
    }

    public List<Student> findAll() {
        return repository.findAll();
    }

    public Student update(Student student) {
        validate(student);
        if (student.getUserID() == null) throw new ValidationException("userID", "no puede ser nulo para actualizar.");
        findById(student.getUserID());
        return repository.update(student);
    }

    public boolean delete(Long id) {
        findById(id);
        return repository.deleteById(id);
    }

    private void validate(Student s) {
        if (s == null) throw new ValidationException("El objeto Estudiante no puede ser nulo.");
        if (isBlank(s.getFirstName())) throw new ValidationException("firstName", "el nombre no puede estar vacío.");
        if (isBlank(s.getLastName()))  throw new ValidationException("lastName",  "el apellido no puede estar vacío.");
        if (isBlank(s.getDocumentNumber())) throw new ValidationException("documentNumber", "el número de documento no puede estar vacío.");
        if (!s.getDocumentNumber().matches("\\d{6,15}")) throw new ValidationException("documentNumber", "debe contener solo dígitos (6-15).");
        if (isBlank(s.getCode())) throw new ValidationException("code", "el código no puede estar vacío.");
        if (s.getStatus() == null) throw new ValidationException("status", "el estado no puede ser nulo.");
        if (isBlank(s.getBirthDate())) throw new ValidationException("birthDate", "la fecha de nacimiento no puede estar vacía.");
        try {
            LocalDate birth = LocalDate.parse(s.getBirthDate());
            if (birth.isAfter(LocalDate.now())) throw new ValidationException("birthDate", "la fecha de nacimiento no puede ser futura.");
        } catch (DateTimeParseException e) {
            throw new ValidationException("birthDate", "formato inválido, use YYYY-MM-DD.");
        }
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
}
