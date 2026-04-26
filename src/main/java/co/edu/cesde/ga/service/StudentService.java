package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.Student;
import java.util.List;

public interface StudentService {
    Student create(Student student);
    Student getById(Long id);
    List<Student> getAll();
    void delete(Long id);
}
