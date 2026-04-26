package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Period;
import java.util.List;

public interface PeriodRepository {
    Period create(Period period);
    Period findById(Long id);
    Period findByCode(String code);
    List<Period> findAll();
    void deleteById(Long id);
}
