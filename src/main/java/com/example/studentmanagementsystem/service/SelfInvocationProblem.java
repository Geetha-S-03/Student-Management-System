package com.example.studentmanagementsystem.service;
import org.springframework.stereotype.Service;

@Service
public class SelfInvocationProblem {
    private final SelfInvocationHelperService helperService;

    public SelfInvocationProblem(SelfInvocationHelperService helperService) {
        this.helperService = helperService;
    }
    public void methodA() {
        System.out.println("Method A Started");
        helperService.methodB();
       // methodB();
    }

    /*public void methodB() {
        System.out.println("Method B Executed");
    }*/
}