package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Student;
import co.edu.cesde.ga.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryInMemory implements StudentRepository {

    private final List<Student> students;
    private Long nextStudentId;

    public StudentRepositoryInMemory() {
        this.students = new ArrayList<>();
        this.nextStudentId = 1L;
    }

    @Override
    public Student create(Student student) {
        if (findByDocumentNumber(student.getDocumentNumber()) != null) {
            return null;
        }
        student.setStudentId(nextStudentId++);
        students.add(student);
        return student;
    }

    @Override
    public Student findById(Long id) {
        return students.stream()
                .filter(s -> s.getStudentId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Student findByDocumentNumber(String documentNumber) {
        return students.stream()
                .filter(s -> s.getDocumentNumber().equals(documentNumber))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Student> findAll() {
        return students;
    }

    @Override
    public void deleteById(Long id) {
        students.removeIf(s -> s.getStudentId().equals(id));
    }
}