package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Persons;
import java.util.List;
import java.util.Optional;

public interface PersonsRepository {
    Persons save(Persons person);
    Optional<Persons> findById(Long id);
    List<Persons> findAll();
    Persons update(Persons person);
    boolean deleteById(Long id);
    boolean existsByDocumentNumber(String documentNumber);
}
