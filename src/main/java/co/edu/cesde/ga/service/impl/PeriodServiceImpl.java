package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.Period;
import co.edu.cesde.ga.repository.PeriodRepository;
import co.edu.cesde.ga.service.PeriodService;

import java.util.List;

public class PeriodServiceImpl implements PeriodService {

    private final PeriodRepository repository;

    public PeriodServiceImpl(PeriodRepository repository) {
        this.repository = repository;
    }

    @Override
    public Period create(Period period) {
        return repository.create(period);
    }

    @Override
    public Period getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Period> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
