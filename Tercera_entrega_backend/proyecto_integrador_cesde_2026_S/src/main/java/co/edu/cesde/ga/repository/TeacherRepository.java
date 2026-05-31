package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Teacher;
import java.util.List;
import java.util.Optional;

public interface TeacherRepository {
    Teacher save(Teacher teacher);
    Optional<Teacher> findById(Long id);
    List<Teacher> findAll();
    Teacher update(Teacher teacher);
    boolean deleteById(Long id);
    boolean existsByDocumentNumber(String documentNumber);
}
