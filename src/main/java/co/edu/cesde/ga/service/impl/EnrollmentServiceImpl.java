package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.Enrollment;
import co.edu.cesde.ga.repository.EnrollmentRepository;
import co.edu.cesde.ga.service.EnrollmentService;

import java.util.List;

public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository repository;

    public EnrollmentServiceImpl(EnrollmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Enrollment create(Enrollment enrollment) {
        return repository.create(enrollment);
    }

    @Override
    public Enrollment getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Enrollment> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
