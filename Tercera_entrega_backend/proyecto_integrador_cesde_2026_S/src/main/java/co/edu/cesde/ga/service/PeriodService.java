package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.EntityNotFoundException;
import co.edu.cesde.ga.exception.InvalidDateRangeException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.Period;
import co.edu.cesde.ga.repository.PeriodRepository;

import java.util.List;

public class PeriodService {

    private final PeriodRepository repository;

    public PeriodService(PeriodRepository repository) {
        this.repository = repository;
    }

    public Period create(Period period) {
        validate(period);
        if (repository.existsByCode(period.getCode())) {
            throw new DuplicateEntityException("Período", "código", period.getCode());
        }
        return repository.save(period);
    }

    public Period findById(Long id) {
        if (id == null || id <= 0) throw new ValidationException("id", "debe ser un número positivo.");
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Período", id));
    }

    public List<Period> findAll() { return repository.findAll(); }

    public Period update(Period period) {
        validate(period);
        if (period.getPeriodId() == null) throw new ValidationException("periodId", "no puede ser nulo para actualizar.");
        findById(period.getPeriodId());
        return repository.update(period);
    }

    public boolean delete(Long id) {
        findById(id);
        return repository.deleteById(id);
    }

    private void validate(Period p) {
        if (p == null) throw new ValidationException("El objeto Período no puede ser nulo.");
        if (isBlank(p.getCode())) throw new ValidationException("code", "el código no puede estar vacío.");
        if (p.getStartDate() == null) throw new ValidationException("startDate", "la fecha de inicio no puede ser nula.");
        if (p.getEndDate() == null)   throw new ValidationException("endDate",   "la fecha de fin no puede ser nula.");
        if (!p.getStartDate().isBefore(p.getEndDate())) throw new InvalidDateRangeException();
    }

    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
}
