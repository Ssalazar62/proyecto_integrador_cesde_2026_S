package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Subject;
import java.util.List;

public interface SubjectRepository {
    Subject create(Subject subject);
    Subject findById(Long id);
    Subject findByCode(String code);
    List<Subject> findAll();
    void deleteById(Long id);
}
