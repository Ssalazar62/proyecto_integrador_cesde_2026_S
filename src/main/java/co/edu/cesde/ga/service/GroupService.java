package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.Group;
import java.util.List;

public interface GroupService {
    Group create(Group group);
    Group getById(Long id);
    List<Group> getAll();
    void delete(Long id);
}
