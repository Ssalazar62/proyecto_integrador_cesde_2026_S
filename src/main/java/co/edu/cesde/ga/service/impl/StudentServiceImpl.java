package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.Student;
import co.edu.cesde.ga.repository.StudentRepository;
import co.edu.cesde.ga.service.StudentService;
import java.util.List;

public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student create(Student student) {
        if (isInvalidStudent(student) || studentRepository.findByDocumentNumber(student.getDocumentNumber())) {
            return null;
        }
        return studentRepository.create(student);
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student findById(Long studentId) {
        return studentRepository.findById(studentId);
    }

    @Override
    public boolean existById(Long studentId) {
        return studentRepository.existById(studentId);
    }

    @Override
    public boolean findByDocumentNumber(String documentNumber) {
        return studentRepository.findByDocumentNumber(documentNumber);
    }

    @Override
    public boolean update(Student student) {
        if (student == null || student.getStudentId() == null) {
            return false;
        }
        return studentRepository.update(student);
    }

    @Override
    public boolean delete(Long studentId) {
        return studentRepository.delete(studentId);
    }

    private boolean isInvalidStudent(Student student) {
        return student == null
                || !isNotBlank(student.getCode())
                || !isNotBlank(student.getDocumentNumber())
                || !isNotBlank(student.getFirstName())
                || !isNotBlank(student.getLastName())
                || student.getStatus() == null
                || !isNotBlank(student.getBirthDate());
    }

    private boolean isNotBlank(String value) {
        return value != null && !value.isBlank();
    }
}
