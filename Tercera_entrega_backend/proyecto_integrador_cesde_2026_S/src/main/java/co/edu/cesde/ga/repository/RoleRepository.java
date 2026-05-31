package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Role;
import java.util.List;
import java.util.Optional;

public interface RoleRepository {
    Role save(Role role);
    Optional<Role> findById(Long id);
    List<Role> findAll();
    Role update(Role role);
    boolean deleteById(Long id);
    boolean existsByName(String name);
}
