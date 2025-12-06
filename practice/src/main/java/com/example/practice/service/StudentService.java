package com.example.practice.service;

import com.example.practice.model.Student;
import com.example.practice.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    StudentRepository repository;
    public Student createStudent(Student student) {
        String hashpwd = passwordEncoder.encode(student.getPassword()); //
        student.setPassword(hashpwd);
        return repository.save(student);
    }
}
