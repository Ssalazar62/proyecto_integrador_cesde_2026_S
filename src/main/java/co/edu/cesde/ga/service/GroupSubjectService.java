package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.GroupSubject;
import java.util.List;

public interface GroupSubjectService {
    GroupSubject create(GroupSubject groupSubject);
    GroupSubject getById(Long id);
    List<GroupSubject> getAll();
    void delete(Long id);
}
