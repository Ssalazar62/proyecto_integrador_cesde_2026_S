package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Program;
import co.edu.cesde.ga.repository.ProgramRepository;

import java.util.*;

public class ProgramRepositoryInMemory implements ProgramRepository {

    private final List<Program> storage = new ArrayList<>();

    @Override
    public Program save(Program program) {
        storage.add(program);
        return program;
    }

    @Override
    public Optional<Program> findById(Long id) {
        return storage.stream()
                .filter(p -> p.getProgramId().equals(id))
                .findFirst();
    }

    @Override
    public List<Program> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public Program update(Program updated) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getProgramId().equals(updated.getProgramId())) {
                storage.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.removeIf(p -> p.getProgramId().equals(id));
    }

    @Override
    public boolean existsByCode(String code) {
        return storage.stream()
                .anyMatch(p -> p.getCode() != null && p.getCode().equals(code));
    }
}
