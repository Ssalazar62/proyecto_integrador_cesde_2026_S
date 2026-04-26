package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Teacher;
import java.util.List;

public interface TeacherRepository {
    Teacher create(Teacher teacher);
    Teacher findById(Long id);
    Teacher findByDocumentNumber(String documentNumber);
    List<Teacher> findAll();
    void deleteById(Long id);
}
