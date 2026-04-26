package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Grade;
import java.util.List;

public interface GradeRepository {
    Grade create(Grade grade);
    Grade findById(Long id);
    List<Grade> findAll();
    void deleteById(Long id);
}
