// Outlook ilə müəllimə göndərilmə tarixi: 18.12.2026
package com.example.demo.student;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> findAll() {
        return repository.findAll().stream().map(StudentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse find(Long id) {
        return StudentResponse.from(requireStudent(id));
    }

    public StudentResponse create(StudentRequest request) {
        validate(request);
        return StudentResponse.from(repository.save(new Student(request.name(), request.email())));
    }

    public StudentResponse update(Long id, StudentRequest request) {
        validate(request);
        Student student = requireStudent(id);
        student.update(request.name(), request.email());
        return StudentResponse.from(student);
    }

    public void delete(Long id) {
        repository.delete(requireStudent(id));
    }

    private void validate(StudentRequest request) {
        if (request == null || request.name() == null || request.name().isBlank()
                || request.name().length() > 100 || request.email() == null
                || request.email().length() > 254
                || !request.email().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Valid name and email are required");
        }
    }

    private Student requireStudent(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }
}