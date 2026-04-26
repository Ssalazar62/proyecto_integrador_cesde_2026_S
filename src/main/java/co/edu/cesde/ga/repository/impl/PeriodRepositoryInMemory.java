package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Period;
import co.edu.cesde.ga.repository.PeriodRepository;

import java.util.ArrayList;
import java.util.List;

public class PeriodRepositoryInMemory implements PeriodRepository {

    private final List<Period> periods;
    private Long nextPeriodId;

    public PeriodRepositoryInMemory() {
        periods = new ArrayList<>();
        nextPeriodId = 1L;
    }

    @Override
    public Period create(Period period) {
        if (findByCode(period.getCode()) != null) return null;
        period.setPeriodId(nextPeriodId++);
        periods.add(period);
        return period;
    }

    @Override
    public Period findById(Long id) {
        return periods.stream()
                .filter(p -> p.getPeriodId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Period findByCode(String code) {
        return periods.stream()
                .filter(p -> p.getCode().equals(code))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Period> findAll() {
        return periods;
    }

    @Override
    public void deleteById(Long id) {
        periods.removeIf(p -> p.getPeriodId().equals(id));
    }
}
