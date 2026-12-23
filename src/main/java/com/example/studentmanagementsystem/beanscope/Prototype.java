package com.example.studentmanagementsystem.beanscope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Prototype {

    public Prototype() {
        System.out.println("Prototype Object Created");
    }
}