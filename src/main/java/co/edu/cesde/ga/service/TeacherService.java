package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.Teacher;
import java.util.List;

public interface TeacherService {
    Teacher create(Teacher teacher);
    Teacher getById(Long id);
    List<Teacher> getAll();
    void delete(Long id);
}