package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.Enrollment;
import java.util.List;

public interface EnrollmentService {
    Enrollment create(Enrollment enrollment);
    Enrollment getById(Long id);
    List<Enrollment> getAll();
    void delete(Long id);
}
