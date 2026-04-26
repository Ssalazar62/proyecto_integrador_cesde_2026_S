package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Persons;
import co.edu.cesde.ga.repository.PersonsRepository;

import java.util.ArrayList;
import java.util.List;

public class PersonsRepositoryInMemory implements PersonsRepository {

    private final List<Persons> persons;
    private Long nextPersonId;

    public PersonsRepositoryInMemory() {
        persons = new ArrayList<>();
        nextPersonId = 1L;
    }

    @Override
    public Persons create(Persons person) {
        person.setUserId(nextPersonId++);
        persons.add(person);
        return person;
    }

    @Override
    public Persons findById(Long id) {
        return persons.stream()
                .filter(p -> p.getUserId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Persons> findAll() {
        return persons;
    }

    @Override
    public void deleteById(Long id) {
        persons.removeIf(p -> p.getUserId().equals(id));
    }
}

