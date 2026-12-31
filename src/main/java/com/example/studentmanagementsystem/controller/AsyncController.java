package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.service.AsyncService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AsyncController {
    private final AsyncService asyncService;

    public AsyncController(AsyncService asyncService) {
        this.asyncService = asyncService;
    }

    @GetMapping("/async/default")
    public String testAsync(){
        System.out.println("Controller: "+Thread.currentThread().getName());
        asyncService.executeTask();
        return "Default Async Response";
    }
    @GetMapping("/async/custom")
    public String customAsync(){
        asyncService.customTask();

        return "Custom Async Response";
    }
    @GetMapping("/async/multiple")
    public String multipleTasks() {

        asyncService.customTask();
        asyncService.customTask();
        asyncService.customTask();
        asyncService.customTask();

        return "Four tasks submitted";
    }

    @GetMapping("/async/queue-test")
    public String queueTest() {

        for (int i = 1; i <= 15; i++) {
            asyncService.customTask();
        }

        return "17 Queue Test Tasks Submitted";
    }
    @GetMapping("/async/rejection-test")
    public String rejectionTest() {

        for (int i = 1; i <= 17; i++) {
            asyncService.customTask();
        }

        return "17 Rejection Test Tasks Submitted";
    }
}
