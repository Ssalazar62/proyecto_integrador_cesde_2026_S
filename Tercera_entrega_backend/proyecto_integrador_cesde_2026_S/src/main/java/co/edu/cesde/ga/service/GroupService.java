package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.EntityNotFoundException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.Group;
import co.edu.cesde.ga.repository.GroupRepository;

import java.util.List;

public class GroupService {

    private final GroupRepository repository;

    public GroupService(GroupRepository repository) {
        this.repository = repository;
    }

    public Group create(Group group) {
        validate(group);
        if (repository.existsByCode(group.getCode())) {
            throw new DuplicateEntityException("Grupo", "código", group.getCode());
        }
        return repository.save(group);
    }

    public Group findById(Long id) {
        if (id == null || id <= 0) throw new ValidationException("id", "debe ser un número positivo.");
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Grupo", id));
    }

    public List<Group> findAll() { return repository.findAll(); }

    public Group update(Group group) {
        validate(group);
        if (group.getGroupId() == null) throw new ValidationException("groupId", "no puede ser nulo para actualizar.");
        findById(group.getGroupId());
        return repository.update(group);
    }

    public boolean delete(Long id) {
        findById(id);
        return repository.deleteById(id);
    }

    private void validate(Group g) {
        if (g == null) throw new ValidationException("El objeto Grupo no puede ser nulo.");
        if (isBlank(g.getCode())) throw new ValidationException("code", "el código no puede estar vacío.");
        if (isBlank(g.getShift())) throw new ValidationException("shift", "la jornada no puede estar vacía.");
        if (g.getProgramId() == null || g.getProgramId() <= 0) throw new ValidationException("programId", "debe ser un número positivo.");
        if (g.getPeriodId() == null || g.getPeriodId() <= 0)   throw new ValidationException("periodId",  "debe ser un número positivo.");
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
}
