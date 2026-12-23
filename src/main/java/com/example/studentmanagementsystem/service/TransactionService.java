package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.io.IOException;
//Rollbacks only for Runtime Exception
@Service
public class TransactionService {
    private final StudentRepository studentRepository;
    public TransactionService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
        @Transactional
        public Student saveStudent(Student student){
            return studentRepository.save(student);
        }
        @Transactional
    public Student saveStudentWithRollback(Student student){
        studentRepository.save(student);
        throw new RuntimeException("Testing Rollback");
        }
        //used to rollback the checkedException rollbackFor
    @Transactional(rollbackFor = IOException.class)
    public Student saveStudentWithCheckedException(Student student) throws IOException{
        studentRepository.save(student);
        throw new IOException("Testing Checked Exception Rollback");
    }
    //It throws the 500 Exception in postman becoz of throw in code but the data commited in the db sucessfully
    @Transactional(noRollbackFor = IOException.class)
    public Student saveStudentWithoutRollback(Student student) throws IOException{
        studentRepository.save(student);
        throw new IOException("Testing for Without Rollback");
    }

    }
