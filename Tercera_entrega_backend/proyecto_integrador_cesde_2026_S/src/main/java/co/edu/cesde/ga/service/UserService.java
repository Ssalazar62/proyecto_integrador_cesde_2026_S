package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.EntityNotFoundException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.User;
import co.edu.cesde.ga.repository.UserRepository;

import java.util.List;

public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User create(User user) {
        validate(user);
        if (repository.existsByUsername(user.getUsername())) {
            throw new DuplicateEntityException("Usuario", "username", user.getUsername());
        }
        if (repository.existsByEmail(user.getEmail())) {
            throw new DuplicateEntityException("Usuario", "email", user.getEmail());
        }
        return repository.save(user);
    }

    public User findById(Long id) {
        if (id == null || id <= 0) throw new ValidationException("id", "debe ser un número positivo.");
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario", id));
    }

    public List<User> findAll() { return repository.findAll(); }

    public User update(User user) {
        validate(user);
        if (user.getUserId() == null) throw new ValidationException("userId", "no puede ser nulo para actualizar.");
        findById(user.getUserId());
        return repository.update(user);
    }

    public boolean delete(Long id) {
        findById(id);
        return repository.deleteById(id);
    }

    private void validate(User u) {
        if (u == null) throw new ValidationException("El objeto Usuario no puede ser nulo.");
        if (isBlank(u.getUsername())) throw new ValidationException("username", "el nombre de usuario no puede estar vacío.");
        if (isBlank(u.getEmail()))    throw new ValidationException("email",    "el email no puede estar vacío.");
        if (!u.getEmail().matches("^[\\w._%+\\-]+@[\\w.\\-]+\\.[a-zA-Z]{2,}$"))
            throw new ValidationException("email", "el formato del email no es válido.");
        if (isBlank(u.getPasswordHash())) throw new ValidationException("passwordHash", "la contraseña no puede estar vacía.");
        if (u.getPasswordHash().length() < 6) throw new ValidationException("passwordHash", "debe tener al menos 6 caracteres.");
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
}
