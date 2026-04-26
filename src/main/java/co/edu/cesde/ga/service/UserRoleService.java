package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.UserRole;
import java.util.List;

public interface UserRoleService {

    UserRole create(UserRole userRole);

    UserRole getById(Long userId, Long roleId);

    List<UserRole> getAll();

    void delete(Long userId, Long roleId);
}
