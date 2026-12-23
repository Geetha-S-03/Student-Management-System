package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PropagationService {
    private final StudentRepository studentRepository;

    public PropagationService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @Transactional(propagation = Propagation.REQUIRED)
    public Student saveStudentRequired(Student student){
        return studentRepository.save(student);
    }
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public Student saveStudentRequiresNew(Student student) {
        return studentRepository.save(student);
    }
    @Transactional(propagation = Propagation.SUPPORTS)
    public Student saveStudentSupports(Student student) {
        return studentRepository.save(student);
    }
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public Student saveStudentNotSupported(Student student) {
        return studentRepository.save(student);
    }
    @Transactional(propagation = Propagation.MANDATORY)
    public Student saveStudentMandatory(Student student) {
        return studentRepository.save(student);
    }

}
