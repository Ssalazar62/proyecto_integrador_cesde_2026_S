package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.GroupSubject;
import co.edu.cesde.ga.repository.GroupSubjectRepository;

import java.util.ArrayList;
import java.util.List;

public class GroupSubjectRepositoryInMemory implements GroupSubjectRepository {

    private final List<GroupSubject> groupSubjects;
    private Long nextGroupSubjectId;

    public GroupSubjectRepositoryInMemory() {
        this.groupSubjects = new ArrayList<>();
        this.nextGroupSubjectId = 1L;
    }

    @Override
    public GroupSubject create(GroupSubject groupSubject) {
        groupSubject.setGroupSubjectId(nextGroupSubjectId++);
        groupSubjects.add(groupSubject);
        return groupSubject;
    }

    @Override
    public GroupSubject findById(Long id) {
        return groupSubjects.stream()
                .filter(gs -> gs.getGroupSubjectId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<GroupSubject> findAll() {
        return groupSubjects;
    }

    @Override
    public void deleteById(Long id) {
        groupSubjects.removeIf(gs -> gs.getGroupSubjectId().equals(id));
    }
}
