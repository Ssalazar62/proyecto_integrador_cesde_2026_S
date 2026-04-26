package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Enrollment;
import co.edu.cesde.ga.repository.EnrollmentRepository;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentRepositoryInMemory implements EnrollmentRepository {

    private final List<Enrollment> enrollments;
    private Long nextEnrollmentId;

    public EnrollmentRepositoryInMemory() {
        this.enrollments = new ArrayList<>();
        this.nextEnrollmentId = 1L;
    }

    @Override
    public Enrollment create(Enrollment enrollment) {
        enrollment.setEnrollmentId(nextEnrollmentId++);
        enrollments.add(enrollment);
        return enrollment;
    }

    @Override
    public Enrollment findById(Long id) {
        return enrollments.stream()
                .filter(e -> e.getEnrollmentId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Enrollment> findAll() {
        return enrollments;
    }

    @Override
    public void deleteById(Long id) {
        enrollments.removeIf(e -> e.getEnrollmentId().equals(id));
    }
}
