package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    Student save(Student student);
    Optional<Student> findById(Long id);
    List<Student> findAll();
    Student update(Student student);
    boolean deleteById(Long id);
    boolean existsByDocumentNumber(String documentNumber);
}
