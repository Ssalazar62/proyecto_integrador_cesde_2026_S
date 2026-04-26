package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Student;
import java.util.List;

public interface StudentRepository {
    Student create(Student student);
    Student findById(Long id);
    Student findByDocumentNumber(String documentNumber);
    List<Student> findAll();
    void deleteById(Long id);
}
