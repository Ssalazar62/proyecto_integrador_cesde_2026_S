package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Student;
import co.edu.cesde.ga.repository.StudentRepository;

import java.util.*;

public class StudentRepositoryInMemory implements StudentRepository {

    private final List<Student> storage = new ArrayList<>();

    @Override
    public Student save(Student student) {
        storage.add(student);
        return student;
    }

    @Override
    public Optional<Student> findById(Long id) {
        return storage.stream()
                .filter(s -> s.getUserID().equals(id))
                .findFirst();
    }

    @Override
    public List<Student> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public Student update(Student updated) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getUserID().equals(updated.getUserID())) {
                storage.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.removeIf(s -> s.getUserID().equals(id));
    }

    @Override
    public boolean existsByDocumentNumber(String documentNumber) {
        return storage.stream()
                .anyMatch(s -> s.getDocumentNumber() != null
                        && s.getDocumentNumber().equals(documentNumber));
    }
}
