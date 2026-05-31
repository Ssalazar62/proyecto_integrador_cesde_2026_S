package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.EntityNotFoundException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.Enrollment;
import co.edu.cesde.ga.repository.EnrollmentRepository;

import java.util.List;

public class EnrollmentService {

    private static final java.util.Set<String> VALID_STATUSES =
            java.util.Set.of("ACTIVE", "INACTIVE", "CANCELLED");

    private final EnrollmentRepository repository;

    public EnrollmentService(EnrollmentRepository repository) {
        this.repository = repository;
    }

    public Enrollment create(Enrollment enrollment) {
        validate(enrollment);
        if (repository.existsByStudentIdAndGroupId(enrollment.getStudentId(), enrollment.getGroupId())) {
            throw new DuplicateEntityException("El estudiante ya está matriculado en este grupo.");
        }
        return repository.save(enrollment);
    }

    public Enrollment findById(Long id) {
        if (id == null || id <= 0) throw new ValidationException("id", "debe ser un número positivo.");
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Matrícula", id));
    }

    public List<Enrollment> findAll() { return repository.findAll(); }

    public Enrollment update(Enrollment enrollment) {
        validate(enrollment);
        if (enrollment.getEnrollmentId() == null) throw new ValidationException("enrollmentId", "no puede ser nulo para actualizar.");
        findById(enrollment.getEnrollmentId());
        return repository.update(enrollment);
    }

    public boolean delete(Long id) {
        findById(id);
        return repository.deleteById(id);
    }

    private void validate(Enrollment e) {
        if (e == null) throw new ValidationException("El objeto Matrícula no puede ser nulo.");
        if (e.getStudentId() == null || e.getStudentId() <= 0) throw new ValidationException("studentId", "debe ser un número positivo.");
        if (e.getGroupId() == null || e.getGroupId() <= 0)     throw new ValidationException("groupId",   "debe ser un número positivo.");
        if (e.getStatus() == null || !VALID_STATUSES.contains(e.getStatus().toUpperCase()))
            throw new ValidationException("status", "debe ser ACTIVE, INACTIVE o CANCELLED.");
        if (e.getEnrolledAt() == null) throw new ValidationException("enrolledAt", "la fecha de matrícula no puede ser nula.");
    }
}
