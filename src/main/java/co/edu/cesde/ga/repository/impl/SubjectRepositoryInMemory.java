package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Subject;
import co.edu.cesde.ga.repository.SubjectRepository;

import java.util.ArrayList;
import java.util.List;

public class SubjectRepositoryInMemory implements SubjectRepository {

    private final List<Subject> subjects;
    private Long nextSubjectId;

    public SubjectRepositoryInMemory() {
        this.subjects = new ArrayList<>();
        this.nextSubjectId = 1L;
    }

    @Override
    public Subject create(Subject subject) {
        if (findByCode(subject.getCode()) != null) {
            return null;
        }
        subject.setSubjectId(nextSubjectId++);
        subjects.add(subject);
        return subject;
    }

    @Override
    public Subject findById(Long id) {
        return subjects.stream()
                .filter(s -> s.getSubjectId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Subject findByCode(String code) {
        return subjects.stream()
                .filter(s -> s.getCode().equals(code))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Subject> findAll() {
        return subjects;
    }

    @Override
    public void deleteById(Long id) {
        subjects.removeIf(s -> s.getSubjectId().equals(id));
    }
}
