
package com.example.studentmanagementsystem.aopaspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class CustomAnnotationAspect {

    // GET http://localhost:8080/custom-annotation
    @Before("@annotation(com.example.studentmanagementsystem.annotation.TrackExecution)")
    public void trackExecution() {
        System.out.println("Custom Annotation AOP Triggered!");
    }
}
