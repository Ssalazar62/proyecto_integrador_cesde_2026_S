package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Persons;
import co.edu.cesde.ga.repository.PersonsRepository;

import java.util.*;

public class PersonsRepositoryInMemory implements PersonsRepository {

    private final List<Persons> storage = new ArrayList<>();

    @Override
    public Persons save(Persons person) {
        storage.add(person);
        return person;
    }

    @Override
    public Optional<Persons> findById(Long id) {
        return storage.stream()
                .filter(p -> p.getUserID().equals(id))
                .findFirst();
    }

    @Override
    public List<Persons> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public Persons update(Persons updated) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getUserID().equals(updated.getUserID())) {
                storage.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.removeIf(p -> p.getUserID().equals(id));
    }

    @Override
    public boolean existsByDocumentNumber(String documentNumber) {
        return storage.stream()
                .anyMatch(p -> p.getDocumentNumber() != null
                        && p.getDocumentNumber().equals(documentNumber));
    }
}
