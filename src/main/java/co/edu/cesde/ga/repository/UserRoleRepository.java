package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.UserRole;
import java.util.List;

public interface UserRoleRepository {

    UserRole create(UserRole userRole);

    UserRole findById(Long userId, Long roleId);

    List<UserRole> findAll();

    void delete(Long userId, Long roleId);
}
