package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Enrollment;
import co.edu.cesde.ga.repository.EnrollmentRepository;

import java.util.*;

public class EnrollmentRepositoryInMemory implements EnrollmentRepository {

    private final List<Enrollment> storage = new ArrayList<>();

    @Override
    public Enrollment save(Enrollment enrollment) {
        storage.add(enrollment);
        return enrollment;
    }

    @Override
    public Optional<Enrollment> findById(Long id) {
        return storage.stream()
                .filter(e -> e.getEnrollmentId().equals(id))
                .findFirst();
    }

    @Override
    public List<Enrollment> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public Enrollment update(Enrollment updated) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getEnrollmentId().equals(updated.getEnrollmentId())) {
                storage.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.removeIf(e -> e.getEnrollmentId().equals(id));
    }

    @Override
    public boolean existsByStudentIdAndGroupId(Long studentId, Long groupId) {
        return storage.stream()
                .anyMatch(e -> e.getStudentId().equals(studentId)
                        && e.getGroupId().equals(groupId));
    }
}
