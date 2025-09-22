package com.example.core.service;

import com.example.core.domain.Student;
import com.example.core.dto.StudentRequest;
import com.example.core.dto.StudentResponse;
import com.example.core.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentResponse create(StudentRequest request) {
        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setYear(request.getYear());

        Student saved = repository.save(student);
        return StudentResponse.from(saved);
    }

    public StudentResponse update(Long id, StudentRequest request) {
        Student student = repository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Student not found with id: " + id));

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setYear(request.getYear());

        Student saved = repository.save(student);
        return StudentResponse.from(saved);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Student not found with id: " + id);
        }
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public StudentResponse get(Long id) {
        Student student = repository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Student not found with id: " + id));
        return StudentResponse.from(student);
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> list() {
        return repository.findAll().stream()
            .map(StudentResponse::from)
            .collect(Collectors.toList());
    }
}