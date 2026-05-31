package co.edu.cesde.ga.service;

import co.edu.cesde.ga.exception.DuplicateEntityException;
import co.edu.cesde.ga.exception.EntityNotFoundException;
import co.edu.cesde.ga.exception.InvalidScoreException;
import co.edu.cesde.ga.exception.ValidationException;
import co.edu.cesde.ga.models.Grade;
import co.edu.cesde.ga.repository.GradeRepository;

import java.util.List;

public class GradeService {

    private final GradeRepository repository;

    public GradeService(GradeRepository repository) {
        this.repository = repository;
    }

    public Grade create(Grade grade) {
        validate(grade);
        if (repository.existsByGroupSubjectIdAndStudentId(grade.getGroupSubjectId(), grade.getStudentId())) {
            throw new DuplicateEntityException("Ya existe una nota para este estudiante en esta materia/grupo.");
        }
        return repository.save(grade);
    }

    public Grade findById(Long id) {
        if (id == null || id <= 0) throw new ValidationException("id", "debe ser un número positivo.");
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Nota", id));
    }

    public List<Grade> findAll() { return repository.findAll(); }

    public Grade update(Grade grade) {
        validate(grade);
        if (grade.getGradeId() == null) throw new ValidationException("gradeId", "no puede ser nulo para actualizar.");
        findById(grade.getGradeId());
        return repository.update(grade);
    }

    public boolean delete(Long id) {
        findById(id);
        return repository.deleteById(id);
    }

    private void validate(Grade g) {
        if (g == null) throw new ValidationException("El objeto Nota no puede ser nulo.");
        if (g.getGroupSubjectId() == null || g.getGroupSubjectId() <= 0) throw new ValidationException("groupSubjectId", "debe ser un número positivo.");
        if (g.getStudentId() == null || g.getStudentId() <= 0)           throw new ValidationException("studentId",      "debe ser un número positivo.");
        if (g.getFinalScore() < 0.0 || g.getFinalScore() > 5.0)          throw new InvalidScoreException(g.getFinalScore());
    }
}
