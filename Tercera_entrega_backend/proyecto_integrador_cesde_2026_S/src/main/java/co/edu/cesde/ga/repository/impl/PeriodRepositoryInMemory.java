package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Period;
import co.edu.cesde.ga.repository.PeriodRepository;

import java.util.*;

public class PeriodRepositoryInMemory implements PeriodRepository {

    private final List<Period> storage = new ArrayList<>();

    @Override
    public Period save(Period period) {
        storage.add(period);
        return period;
    }

    @Override
    public Optional<Period> findById(Long id) {
        return storage.stream()
                .filter(p -> p.getPeriodId().equals(id))
                .findFirst();
    }

    @Override
    public List<Period> findAll() {
        return Collections.unmodifiableList(storage);
    }

    @Override
    public Period update(Period updated) {
        for (int i = 0; i < storage.size(); i++) {
            if (storage.get(i).getPeriodId().equals(updated.getPeriodId())) {
                storage.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.removeIf(p -> p.getPeriodId().equals(id));
    }

    @Override
    public boolean existsByCode(String code) {
        return storage.stream()
                .anyMatch(p -> p.getCode() != null && p.getCode().equals(code));
    }
}
