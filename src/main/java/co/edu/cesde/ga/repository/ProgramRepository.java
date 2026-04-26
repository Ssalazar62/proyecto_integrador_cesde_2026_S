package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Program;
import java.util.List;

public interface ProgramRepository {
    Program create(Program program);
    Program findById(Long id);
    Program findByCode(String code);
    List<Program> findAll();
    void deleteById(Long id);
}
