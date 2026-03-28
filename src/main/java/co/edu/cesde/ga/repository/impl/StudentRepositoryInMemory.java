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
        if (student == null || findByDocumentNumber(student.getDocumentNumber())) {
            return null;
        }
        student.setStudentId(nextStudentId++);
        students.add(student);
        return student;
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    @Override
    public Student findById(Long studentId) {
        if (studentId == null) return null;
        for (Student s : students) {
            if (studentId.equals(s.getStudentId())) return s;
        }
        return null;
    }

    @Override
    public boolean existById(Long studentId) {
        // IMPORTANTE: Sin la 's' final para que coincida con tu interfaz
        return findById(studentId) != null;
    }

    @Override
    public boolean findByDocumentNumber(String documentNumber) {
        if (documentNumber == null || documentNumber.isBlank()) return false;
        for (Student s : students) {
            if (documentNumber.equals(s.getDocumentNumber())) return true;
        }
        return false;
    }

    @Override
    public boolean update(Student updatedStudent) {
        if (updatedStudent == null || updatedStudent.getStudentId() == null) return false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(updatedStudent.getStudentId())) {
                students.set(i, updatedStudent);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean delete(Long studentId) {
        // Asegúrate que en la interfaz diga 'delete' y no 'delate'
        Student student = findById(studentId);
        if (student == null) return false;
        return students.remove(student);
    }
}