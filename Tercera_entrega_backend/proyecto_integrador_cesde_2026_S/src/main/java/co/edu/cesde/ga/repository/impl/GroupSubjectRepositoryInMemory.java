package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.GroupSubject;
import co.edu.cesde.ga.repository.GroupSubjectRepository;

import java.util.*;

public class GroupSubjectRepositoryInMemory implements GroupSubjectRepository {

    private final List<GroupSubject> storage = new ArrayList<>();

    @Override
    public GroupSubject save(GroupSubject gs) {
        storage.add(gs);
        return gs;
    }

    @Override
    public Optional<GroupSubject> findById(Long id) {
        return storage.stream()
                .filter(g -> g.getGroupSubjectId().equals(id))
                .findFirst();
    }

    @Override
    public List<GroupSubject> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public GroupSubject update(GroupSubject updated) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getGroupSubjectId().equals(updated.getGroupSubjectId())) {
                storage.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.removeIf(g -> g.getGroupSubjectId().equals(id));
    }

    @Override
    public boolean existsByGroupIdAndSubjectId(Long groupId, Long subjectId) {
        return storage.stream()
                .anyMatch(g -> g.getGroupId().equals(groupId)
                        && g.getSubjectId().equals(subjectId));
    }
}
