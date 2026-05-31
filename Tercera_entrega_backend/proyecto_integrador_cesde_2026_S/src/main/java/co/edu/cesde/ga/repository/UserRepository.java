package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.User;
import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findById(Long id);
    List<User> findAll();
    User update(User user);
    boolean deleteById(Long id);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
