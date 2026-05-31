package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Grade;
import java.util.List;
import java.util.Optional;

public interface GradeRepository {
    Grade save(Grade grade);
    Optional<Grade> findById(Long id);
    List<Grade> findAll();
    Grade update(Grade grade);
    boolean deleteById(Long id);
    boolean existsByGroupSubjectIdAndStudentId(Long groupSubjectId, Long studentId);
}
