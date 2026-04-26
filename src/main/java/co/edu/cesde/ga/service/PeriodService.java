package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.Period;
import java.util.List;

public interface PeriodService {
    Period create(Period period);
    Period getById(Long id);
    List<Period> getAll();
    void delete(Long id);
}

