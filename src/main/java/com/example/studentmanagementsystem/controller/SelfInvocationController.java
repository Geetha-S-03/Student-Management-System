package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.service.SelfInvocationProblem;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SelfInvocationController {

    private final SelfInvocationProblem selfInvocationProblem;

    public SelfInvocationController(SelfInvocationProblem selfInvocationProblem) {
        this.selfInvocationProblem = selfInvocationProblem;
    }

    @GetMapping("/self-invocation")
    public String testSelfInvocation() {
        selfInvocationProblem.methodA();
        return "Self Invocation Test Completed";
    }
}