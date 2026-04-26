package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.Persons;
import co.edu.cesde.ga.repository.PersonsRepository;
import co.edu.cesde.ga.service.PersonsService;

import java.util.List;

public class PersonsServiceImpl implements PersonsService {

    private final PersonsRepository repository;

    public PersonsServiceImpl(PersonsRepository repository) {
        this.repository = repository;
    }

    public Persons create(Persons person) {
        return repository.create(person);
    }

    public Persons getById(Long id) {
        return repository.findById(id);
    }

    public List<Persons> getAll() {
        return repository.findAll();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}