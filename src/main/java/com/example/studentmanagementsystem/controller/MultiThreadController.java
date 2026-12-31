package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.service.MultiThreadService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MultiThreadController {

    private final MultiThreadService multiThreadService;

    public MultiThreadController(MultiThreadService multiThreadService) {
        this.multiThreadService = multiThreadService;
    }

    @GetMapping("/multithreading")
    public String testMultiThreading() {

        multiThreadService.manualThreadTask();

        return "Main Thread Completed";
    }
}