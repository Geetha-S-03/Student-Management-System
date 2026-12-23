package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.service.TransactionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/transaction")
public class TransactionController {
    private final TransactionService transactionService;
    public TransactionController(TransactionService transactionService){
        this.transactionService=transactionService;
    }
    @PostMapping("/save")
    public Student saveStudent(@RequestBody Student student){
        return transactionService.saveStudent(student);
    }
    @PostMapping("/rollback")
    public Student saveStudentWithRollback(@RequestBody Student student) {
        return transactionService.saveStudentWithRollback(student);
    }
    @PostMapping("/checked-rollback")
    public Student saveStudentWithCheckedException(@RequestBody Student student) throws IOException{
        return transactionService.saveStudentWithCheckedException(student);
    }
    @PostMapping("/checked-norollback")
    public Student saveStudentWithoutRollback(@RequestBody Student student) throws IOException{
        return
                transactionService.saveStudentWithoutRollback(student);
    }


}
