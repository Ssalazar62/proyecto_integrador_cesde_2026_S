package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.GroupSubject;
import java.util.List;

public interface GroupSubjectRepository {
    GroupSubject create(GroupSubject groupSubject);
    GroupSubject findById(Long id);
    List<GroupSubject> findAll();
    void deleteById(Long id);
}