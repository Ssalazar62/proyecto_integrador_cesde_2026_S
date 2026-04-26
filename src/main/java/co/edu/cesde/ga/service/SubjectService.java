package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.Subject;
import java.util.List;

public interface SubjectService {
    Subject create(Subject subject);
    Subject getById(Long id);
    List<Subject> getAll();
    void delete(Long id);
}