package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Subject;
import java.util.List;
import java.util.Optional;

public interface SubjectRepository {
    Subject save(Subject subject);
    Optional<Subject> findById(Long id);
    List<Subject> findAll();
    Subject update(Subject subject);
    boolean deleteById(Long id);
    boolean existsByCode(String code);
}
