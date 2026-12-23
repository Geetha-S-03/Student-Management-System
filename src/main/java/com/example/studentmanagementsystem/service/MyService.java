
package com.example.studentmanagementsystem.service;

import org.springframework.stereotype.Component;

@Component
public class MyService {

    public void fieldInjection() {
        System.out.println("Hello! Field Injection Working");
    }

    public void constructorInjection() {
        System.out.println("Hello! Constructor Injection Working");
    }

    public void SetterInjection() {
        System.out.println("Hello! Setter Injection Working");
    }

    public String getStudentDetails() {
        return "Student Name: Geetha\n" +
                "Department: CSE\n" +
                "College: KSRCT";
    }
}
