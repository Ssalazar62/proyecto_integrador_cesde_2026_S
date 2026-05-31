package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Enrollment;
import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository {
    Enrollment save(Enrollment enrollment);
    Optional<Enrollment> findById(Long id);
    List<Enrollment> findAll();
    Enrollment update(Enrollment enrollment);
    boolean deleteById(Long id);
    boolean existsByStudentIdAndGroupId(Long studentId, Long groupId);
}
