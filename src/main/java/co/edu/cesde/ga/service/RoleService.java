package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.Role;
import java.util.List;

public interface RoleService {

    Role create(Role role);

    Role getById(Long id);

    List<Role> getAll();

    void delete(Long id);
}
