package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Enrollment;
import java.util.List;

public interface EnrollmentRepository {
    Enrollment create(Enrollment enrollment);
    Enrollment findById(Long id);
    List<Enrollment> findAll();
    void deleteById(Long id);
}
