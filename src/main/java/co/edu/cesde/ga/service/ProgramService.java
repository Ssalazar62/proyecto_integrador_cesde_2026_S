package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.Program;
import java.util.List;

public interface ProgramService {
    Program create(Program program);
    Program getById(Long id);
    List<Program> getAll();
    void delete(Long id);
}
