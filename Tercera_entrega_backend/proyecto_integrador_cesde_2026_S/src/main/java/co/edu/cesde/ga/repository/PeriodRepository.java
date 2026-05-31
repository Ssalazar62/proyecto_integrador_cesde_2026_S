package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Period;
import java.util.List;
import java.util.Optional;

public interface PeriodRepository {
    Period save(Period period);
    Optional<Period> findById(Long id);
    List<Period> findAll();
    Period update(Period period);
    boolean deleteById(Long id);
    boolean existsByCode(String code);
}
