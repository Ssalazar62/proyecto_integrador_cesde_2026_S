package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Group;
import java.util.List;
import java.util.Optional;

public interface GroupRepository {
    Group save(Group group);
    Optional<Group> findById(Long id);
    List<Group> findAll();
    Group update(Group group);
    boolean deleteById(Long id);
    boolean existsByCode(String code);
}
