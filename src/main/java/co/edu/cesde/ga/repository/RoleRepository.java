package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Role;
import java.util.List;

public interface RoleRepository {
    Role create(Role role);
    Role findById(Long id);
    List<Role> findAll();
    void deleteById(Long id);
}
