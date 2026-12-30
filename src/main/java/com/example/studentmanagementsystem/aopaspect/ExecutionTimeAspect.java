
package com.example.studentmanagementsystem.aopaspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Aspect
@Component
@Order(3)
public class ExecutionTimeAspect {

    // GET http://localhost:8080/student/count/CSE
    @Around("execution(* com.example.studentmanagementsystem.service.StudentService.*(..))")
    public Object calculateExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {

        System.out.println("ExecutionTimeAspect Started");

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        long executionTime = end - start;

        System.out.println("Method: " + joinPoint.getSignature().getName());
        System.out.println("Execution Time: " + executionTime + " ms");

        return result;
    }
}
