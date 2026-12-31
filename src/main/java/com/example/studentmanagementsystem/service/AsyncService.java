package com.example.studentmanagementsystem.service;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AsyncService {
    @Async
    public void executeTask(){
        System.out.println("Async Task Started");
        System.out.println("Thread Name: " +
                Thread.currentThread().getName());
        try{


            Thread.sleep(5000);
        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
        System.out.println("Async Task Completed");
    }
    // Custom Executor
    @Async("taskExecutor")
    public void customTask() {

        System.out.println("Custom Task Started");

        System.out.println("Custom Thread: " +
                Thread.currentThread().getName());

        try {
            Thread.sleep(15000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Custom Task Completed");
    }
}
