package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Program;
import java.util.List;
import java.util.Optional;

public interface ProgramRepository {
    Program save(Program program);
    Optional<Program> findById(Long id);
    List<Program> findAll();
    Program update(Program program);
    boolean deleteById(Long id);
    boolean existsByCode(String code);
}
