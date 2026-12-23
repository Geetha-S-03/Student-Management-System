package com.example.studentmanagementsystem.service;
import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class IsolationService {

    private final StudentRepository studentRepository;

    public IsolationService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
