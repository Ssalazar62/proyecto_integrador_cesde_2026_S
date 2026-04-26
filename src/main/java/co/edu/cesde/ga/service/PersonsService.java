package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.Persons;
import java.util.List;

public interface PersonsService {
    Persons create(Persons person);
    Persons getById(Long id);
    List<Persons> getAll();
    void delete(Long id);
}
