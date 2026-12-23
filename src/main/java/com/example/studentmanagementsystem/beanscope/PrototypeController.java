package com.example.studentmanagementsystem.beanscope;

import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PrototypeController {

    private final ApplicationContext context;

    public PrototypeController(ApplicationContext context) {
        this.context = context;
    }

    @GetMapping("/prototype")
    public void testPrototype() {

        Prototype obj1 = context.getBean(Prototype.class);
        Prototype obj2 = context.getBean(Prototype.class);

        System.out.println(obj1 == obj2);
    }
}