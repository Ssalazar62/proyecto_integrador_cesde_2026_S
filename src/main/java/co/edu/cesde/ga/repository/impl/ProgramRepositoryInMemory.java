package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Program;
import co.edu.cesde.ga.repository.ProgramRepository;

import java.util.ArrayList;
import java.util.List;

public class ProgramRepositoryInMemory implements ProgramRepository {

    private final List<Program> programs;
    private Long nextProgramId;

    public ProgramRepositoryInMemory() {
        programs = new ArrayList<>();
        nextProgramId = 1L;
    }

    @Override
    public Program create(Program program) {
        if (findByCode(program.getCode()) != null) {
            return null;
        }
        program.setProgramId(nextProgramId++);
        programs.add(program);
        return program;
    }

    @Override
    public Program findById(Long id) {
        return programs.stream()
                .filter(p -> p.getProgramId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Program findByCode(String code) {
        return programs.stream()
                .filter(p -> p.getCode().equals(code))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Program> findAll() {
        return programs;
    }

    @Override
    public void deleteById(Long id) {
        programs.removeIf(p -> p.getProgramId().equals(id));
    }
}
