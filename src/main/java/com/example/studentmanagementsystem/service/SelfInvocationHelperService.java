package com.example.studentmanagementsystem.service;

import org.springframework.stereotype.Service;

@Service
public class SelfInvocationHelperService {

    public void methodB() {
        System.out.println("Method B Executed");
    }
}