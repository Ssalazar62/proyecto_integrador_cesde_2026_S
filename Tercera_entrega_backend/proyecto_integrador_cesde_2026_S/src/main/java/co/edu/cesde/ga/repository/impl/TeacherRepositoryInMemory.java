package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Teacher;
import co.edu.cesde.ga.repository.TeacherRepository;

import java.util.*;

public class TeacherRepositoryInMemory implements TeacherRepository {

    private final List<Teacher> storage = new ArrayList<>();

    @Override
    public Teacher save(Teacher teacher) {
        storage.add(teacher);
        return teacher;
    }

    @Override
    public Optional<Teacher> findById(Long id) {
        return storage.stream()
                .filter(t -> t.getUserID().equals(id))
                .findFirst();
    }

    @Override
    public List<Teacher> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public Teacher update(Teacher updated) {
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
        return storage.removeIf(t -> t.getUserID().equals(id));
    }

    @Override
    public boolean existsByDocumentNumber(String documentNumber) {
        return storage.stream()
                .anyMatch(t -> t.getDocumentNumber() != null
                        && t.getDocumentNumber().equals(documentNumber));
    }
}
