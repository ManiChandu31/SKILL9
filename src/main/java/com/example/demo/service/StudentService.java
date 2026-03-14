package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.exception.StudentNotFoundException;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    // Get student by ID
    public Student getStudent(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student with ID " + id + " not found"));
    }

    // Save student (for POST API)
    public Student saveStudent(Student student) {
        return repository.save(student);
    }
}