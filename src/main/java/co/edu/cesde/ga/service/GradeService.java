package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.Grade;
import java.util.List;

public interface GradeService {
    Grade create(Grade grade);
    Grade getById(Long id);
    List<Grade> getAll();
    void delete(Long id);
}
