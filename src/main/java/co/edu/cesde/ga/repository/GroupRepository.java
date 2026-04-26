package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Group;
import java.util.List;

public interface GroupRepository {
    Group create(Group group);
    Group findById(Long id);
    Group findByCode(String code);
    List<Group> findAll();
    void deleteById(Long id);
}

