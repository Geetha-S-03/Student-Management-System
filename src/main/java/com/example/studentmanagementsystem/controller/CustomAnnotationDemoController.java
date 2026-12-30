package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.service.CustomAnnotationDemoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomAnnotationDemoController {

    private final CustomAnnotationDemoService demoService;

    public CustomAnnotationDemoController(
            CustomAnnotationDemoService demoService) {
        this.demoService = demoService;
    }

    @GetMapping("/custom-annotation")
    public String testCustomAnnotation() {

        demoService.demoMethod();

        return "Custom Annotation Test Completed";
    }
}