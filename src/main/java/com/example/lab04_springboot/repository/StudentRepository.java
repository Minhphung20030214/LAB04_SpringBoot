package com.example.lab04_springboot.repository;

import com.example.lab04_springboot.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
