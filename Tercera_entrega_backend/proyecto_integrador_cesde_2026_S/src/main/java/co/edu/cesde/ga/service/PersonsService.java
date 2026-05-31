package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.EntityNotFoundException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.Persons;
import co.edu.cesde.ga.repository.PersonsRepository;

import java.util.List;

public class PersonsService {

    private final PersonsRepository repository;

    public PersonsService(PersonsRepository repository) {
        this.repository = repository;
    }

    public Persons create(Persons person) {
        validate(person);
        if (repository.existsByDocumentNumber(person.getDocumentNumber())) {
            throw new DuplicateEntityException("Persona", "número de documento", person.getDocumentNumber());
        }
        return repository.save(person);
    }

    public Persons findById(Long id) {
        if (id == null || id <= 0) throw new ValidationException("id", "debe ser un número positivo.");
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Persona", id));
    }

    public List<Persons> findAll() {
        return repository.findAll();
    }

    public Persons update(Persons person) {
        validate(person);
        if (person.getUserID() == null) throw new ValidationException("userID", "no puede ser nulo para actualizar.");
        findById(person.getUserID()); // verifica que exista
        return repository.update(person);
    }

    public boolean delete(Long id) {
        findById(id); // verifica que exista
        return repository.deleteById(id);
    }

    private void validate(Persons p) {
        if (p == null) throw new ValidationException("El objeto Persona no puede ser nulo.");
        if (isBlank(p.getFirstName())) throw new ValidationException("firstName", "el nombre no puede estar vacío.");
        if (isBlank(p.getLastName()))  throw new ValidationException("lastName",  "el apellido no puede estar vacío.");
        if (isBlank(p.getDocumentNumber())) throw new ValidationException("documentNumber", "el número de documento no puede estar vacío.");
        if (!p.getDocumentNumber().matches("\\d{6,15}")) throw new ValidationException("documentNumber", "debe contener solo dígitos (6-15).");
        if (isBlank(p.getCode())) throw new ValidationException("code", "el código no puede estar vacío.");
        if (p.getStatus() == null) throw new ValidationException("status", "el estado no puede ser nulo.");
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
