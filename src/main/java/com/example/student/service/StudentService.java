package com.example.student.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // filter out any student with a blank name before returning
    public List<Student> getAll() {
        return repository.findAll().stream()
                .filter(s -> s.getName() != null && !s.getName().isBlank())
                .toList();
    }

    public Student getById(Long id) {
        return repository.findAll().stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    public Student create(Student student) {
        return repository.save(student);
    }

    public Student update(Long id, Student incoming) {
        Student existing = findOrThrow(id);
        existing.setName(incoming.getName());
        existing.setEmail(incoming.getEmail());
        existing.setAge(incoming.getAge());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private Student findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }
}
