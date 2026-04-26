package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Teacher;
import co.edu.cesde.ga.repository.TeacherRepository;

import java.util.ArrayList;
import java.util.List;

public class TeacherRepositoryInMemory implements TeacherRepository {

    private final List<Teacher> teachers;
    private Long nextTeacherId;

    public TeacherRepositoryInMemory() {
        this.teachers = new ArrayList<>();
        this.nextTeacherId = 1L;
    }

    @Override
    public Teacher create(Teacher teacher) {
        if (findByDocumentNumber(teacher.getDocumentNumber()) != null) {
            return null;
        }
        teacher.setTeacherId(nextTeacherId++);
        teachers.add(teacher);
        return teacher;
    }

    @Override
    public Teacher findById(Long id) {
        return teachers.stream()
                .filter(t -> t.getTeacherId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Teacher findByDocumentNumber(String documentNumber) {
        return teachers.stream()
                .filter(t -> t.getDocumentNumber().equals(documentNumber))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Teacher> findAll() {
        return teachers;
    }

    @Override
    public void deleteById(Long id) {
        teachers.removeIf(t -> t.getTeacherId().equals(id));
    }
}

