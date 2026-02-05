package com.example.lab04_springboot.service;

import com.example.lab04_springboot.model.Student;
import com.example.lab04_springboot.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    // READ
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // CREATE + UPDATE
    public void saveStudent(Student student) {
        repo.save(student);
    }

    // READ by ID
    public Student getStudentById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // DELETE
    public void deleteStudent(Integer id) {
        repo.deleteById(id);
    }
}
