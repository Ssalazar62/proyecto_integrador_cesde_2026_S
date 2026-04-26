package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.User;
import java.util.List;

public interface UserService {

    User create(User user);

    User getById(Long id);

    List<User> getAll();

    void delete(Long id);
}
