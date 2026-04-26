package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Grade;
import co.edu.cesde.ga.repository.GradeRepository;

import java.util.ArrayList;
import java.util.List;

public class GradeRepositoryInMemory implements GradeRepository {

    private final List<Grade> grades;
    private Long nextGradeId;

    public GradeRepositoryInMemory() {
        grades = new ArrayList<>();
        nextGradeId = 1L;
    }

    @Override
    public Grade create(Grade grade) {
        grade.setGradeId(nextGradeId++);
        grades.add(grade);
        return grade;
    }

    @Override
    public Grade findById(Long id) {
        return grades.stream()
                .filter(g -> g.getGradeId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Grade> findAll() {
        return grades;
    }

    @Override
    public void deleteById(Long id) {
        grades.removeIf(g -> g.getGradeId().equals(id));
    }
}