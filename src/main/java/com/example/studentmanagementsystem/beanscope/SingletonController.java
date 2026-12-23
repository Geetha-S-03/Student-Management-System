package com.example.studentmanagementsystem.beanscope;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class SingletonController {

    private final Singleton obj1;
    private final Singleton obj2;

    public SingletonController(Singleton obj1, Singleton obj2) {
        this.obj1 = obj1;
        this.obj2 = obj2;

        System.out.println(obj1 == obj2);
    }
}