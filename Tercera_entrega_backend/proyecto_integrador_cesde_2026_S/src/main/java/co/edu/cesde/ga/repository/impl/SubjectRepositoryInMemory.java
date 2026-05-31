package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Subject;
import co.edu.cesde.ga.repository.SubjectRepository;

import java.util.*;

public class SubjectRepositoryInMemory implements SubjectRepository {

    private final List<Subject> storage = new ArrayList<>();

    @Override
    public Subject save(Subject subject) {
        storage.add(subject);
        return subject;
    }

    @Override
    public Optional<Subject> findById(Long id) {
        return storage.stream()
                .filter(s -> s.getSubjectId().equals(id))
                .findFirst();
    }

    @Override
    public List<Subject> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public Subject update(Subject updated) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getSubjectId().equals(updated.getSubjectId())) {
                storage.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.removeIf(s -> s.getSubjectId().equals(id));
    }

    @Override
    public boolean existsByCode(String code) {
        return storage.stream()
                .anyMatch(s -> s.getCode() != null && s.getCode().equals(code));
    }
}
