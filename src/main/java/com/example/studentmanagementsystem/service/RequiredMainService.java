package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.entity.Student;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RequiredMainService {

        private final PropagationService propagationService;
        public RequiredMainService(PropagationService propagationService) {
            this.propagationService = propagationService;
        }
    //Existing Transaction
    @Transactional
    public Student saveStudentMain(Student student) {
        //call new transaction the new Transaction is required soo join with existing transaction
        return propagationService.saveStudentRequired(student);
    }
    @Transactional
    public Student saveStudentMainWithRollback(Student student) {
        propagationService.saveStudentRequired(student);
        throw new RuntimeException("Testing REQUIRED Rollback");
    }
    @Transactional
    public Student saveStudentWithRequiresNew(Student student) {
        return propagationService.saveStudentRequiresNew(student);
    }
    @Transactional
    public Student saveStudentWithRequiresNewRollback(Student student) {
        propagationService.saveStudentRequiresNew(student);
        throw new RuntimeException("Testing REQUIRES_NEW Rollback");
    }
    @Transactional
    public Student saveStudentWithSupports(Student student) {
        return propagationService.saveStudentSupports(student);
    }
    @Transactional
    public Student saveStudentWithNotSupported(Student student) {
        return propagationService.saveStudentNotSupported(student);
    }
    @Transactional
    public Student saveStudentWithMandatory(Student student) {
        return propagationService.saveStudentMandatory(student);
    }
}
