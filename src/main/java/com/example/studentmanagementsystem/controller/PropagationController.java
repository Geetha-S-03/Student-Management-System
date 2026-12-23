
package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.service.PropagationService;
import com.example.studentmanagementsystem.service.RequiredMainService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/propagation")
public class PropagationController {

    private final PropagationService propagationService;
    private final RequiredMainService requiredMainService;

    public PropagationController(
            PropagationService propagationService,
            RequiredMainService requiredMainService) {

        this.propagationService = propagationService;
        this.requiredMainService = requiredMainService;
    }

    // POST http://localhost:8080/propagation/required
    // Direct REQUIRED transaction
    @PostMapping("/required")
    public Student saveStudentRequired(@RequestBody Student student) {
        return propagationService.saveStudentRequired(student);
    }

    // POST http://localhost:8080/propagation/required-existing
    // REQUIRED with existing transaction
    @PostMapping("/required-existing")
    public Student saveStudentMain(@RequestBody Student student) {
        return requiredMainService.saveStudentMain(student);
    }

    // POST http://localhost:8080/propagation/required-rollback
    // REQUIRED rollback test
    @PostMapping("/required-rollback")
    public Student saveStudentMainWithRollback(@RequestBody Student student) {
        return requiredMainService.saveStudentMainWithRollback(student);
    }

    // POST http://localhost:8080/propagation/requires-new-rollback
    // REQUIRES_NEW rollback test
    @PostMapping("/requires-new-rollback")
    public Student saveStudentWithRequiresNewRollback(@RequestBody Student student) {
        return requiredMainService.saveStudentWithRequiresNewRollback(student);
    }

    // POST http://localhost:8080/propagation/supports
    // SUPPORTS transaction
    @PostMapping("/supports")
    public Student saveStudentWithSupports(@RequestBody Student student) {
        return requiredMainService.saveStudentWithSupports(student);
    }

    // POST http://localhost:8080/propagation/not-supported
    // NOT_SUPPORTED transaction
    @PostMapping("/not-supported")
    public Student saveStudentWithNotSupported(@RequestBody Student student) {
        return requiredMainService.saveStudentWithNotSupported(student);
    }

    // POST http://localhost:8080/propagation/mandatory
    // MANDATORY transaction
    @PostMapping("/mandatory")
    public Student saveStudentWithMandatory(@RequestBody Student student) {
        return requiredMainService.saveStudentWithMandatory(student);
    }
}
