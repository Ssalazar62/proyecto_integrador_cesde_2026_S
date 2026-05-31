package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.EntityNotFoundException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.GroupSubject;
import co.edu.cesde.ga.repository.GroupSubjectRepository;

import java.util.List;

public class GroupSubjectService {

    private final GroupSubjectRepository repository;

    public GroupSubjectService(GroupSubjectRepository repository) {
        this.repository = repository;
    }

    public GroupSubject create(GroupSubject gs) {
        validate(gs);
        if (repository.existsByGroupIdAndSubjectId(gs.getGroupId(), gs.getSubjectId())) {
            throw new DuplicateEntityException("La materia ya está asignada a este grupo.");
        }
        return repository.save(gs);
    }

    public GroupSubject findById(Long id) {
        if (id == null || id <= 0) throw new ValidationException("id", "debe ser un número positivo.");
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("GroupSubject", id));
    }

    public List<GroupSubject> findAll() { return repository.findAll(); }

    public GroupSubject update(GroupSubject gs) {
        validate(gs);
        if (gs.getGroupSubjectId() == null) throw new ValidationException("groupSubjectId", "no puede ser nulo para actualizar.");
        findById(gs.getGroupSubjectId());
        return repository.update(gs);
    }

    public boolean delete(Long id) {
        findById(id);
        return repository.deleteById(id);
    }

    private void validate(GroupSubject gs) {
        if (gs == null) throw new ValidationException("El objeto GroupSubject no puede ser nulo.");
        if (gs.getGroupId() == null || gs.getGroupId() <= 0)     throw new ValidationException("groupId",   "debe ser un número positivo.");
        if (gs.getSubjectId() == null || gs.getSubjectId() <= 0) throw new ValidationException("subjectId", "debe ser un número positivo.");
        if (gs.getTeacherId() == null || gs.getTeacherId() <= 0) throw new ValidationException("teacherId", "debe ser un número positivo.");
    }
}
