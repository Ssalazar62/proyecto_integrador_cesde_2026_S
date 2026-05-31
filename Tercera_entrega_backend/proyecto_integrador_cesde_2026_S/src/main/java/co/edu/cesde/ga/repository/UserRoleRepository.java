package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.UserRole;
import java.util.List;
import java.util.Optional;

public interface UserRoleRepository {
    UserRole save(UserRole userRole);
    List<UserRole> findAll();
    boolean deleteByUserIdAndRoleId(Long userId, Long roleId);
    boolean existsByUserIdAndRoleId(Long userId, Long roleId);
}
