package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.GroupSubject;
import java.util.List;
import java.util.Optional;

public interface GroupSubjectRepository {
    GroupSubject save(GroupSubject gs);
    Optional<GroupSubject> findById(Long id);
    List<GroupSubject> findAll();
    GroupSubject update(GroupSubject gs);
    boolean deleteById(Long id);
    boolean existsByGroupIdAndSubjectId(Long groupId, Long subjectId);
}
