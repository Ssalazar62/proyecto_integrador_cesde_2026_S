package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Grade;
import co.edu.cesde.ga.repository.GradeRepository;

import java.util.*;

public class GradeRepositoryInMemory implements GradeRepository {

    private final List<Grade> storage = new ArrayList<>();

    @Override
    public Grade save(Grade grade) {
        storage.add(grade);
        return grade;
    }

    @Override
    public Optional<Grade> findById(Long id) {
        return storage.stream()
                .filter(g -> g.getGradeId().equals(id))
                .findFirst();
    }

    @Override
    public List<Grade> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public Grade update(Grade updated) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getGradeId().equals(updated.getGradeId())) {
                storage.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.removeIf(g -> g.getGradeId().equals(id));
    }

    @Override
    public boolean existsByGroupSubjectIdAndStudentId(Long groupSubjectId, Long studentId) {
        return storage.stream()
                .anyMatch(g -> g.getGroupSubjectId().equals(groupSubjectId)
                        && g.getStudentId().equals(studentId));
    }
}
