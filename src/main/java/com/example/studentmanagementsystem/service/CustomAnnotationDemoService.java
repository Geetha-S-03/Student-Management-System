package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.annotation.TrackExecution;
import org.springframework.stereotype.Service;

@Service
public class CustomAnnotationDemoService {

    @TrackExecution
    public void demoMethod() {
        System.out.println("Custom Annotation Method Executed");
    }
}