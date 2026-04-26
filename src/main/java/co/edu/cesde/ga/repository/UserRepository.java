package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.User;
import java.util.List;

public interface UserRepository {

    User create(User user);

    User findById(Long id);

    User findByUsername(String username);

    List<User> findAll();

    void deleteById(Long id);
}

