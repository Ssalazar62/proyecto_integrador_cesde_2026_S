package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Persons;
import java.util.List;

public interface PersonsRepository {
    Persons create(Persons person);
    Persons findById(Long id);
    List<Persons> findAll();
    void deleteById(Long id);
}
