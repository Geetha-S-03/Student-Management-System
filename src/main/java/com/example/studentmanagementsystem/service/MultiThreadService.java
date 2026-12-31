package com.example.studentmanagementsystem.service;

import org.springframework.stereotype.Service;

@Service
public class MultiThreadService {
    public void manualThreadTask() {

        for (int i = 1; i <= 3; i++) {

            int taskNumber = i;

            Thread thread = new Thread(() -> {

                System.out.println(
                        "Task Started: " + taskNumber
                );

                System.out.println(
                        "Thread Name: " +
                                Thread.currentThread().getName()
                );

                System.out.println(
                        "Task Completed: " + taskNumber
                );

            });

            thread.start();
        }
    }

}
