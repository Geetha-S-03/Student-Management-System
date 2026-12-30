
package com.example.studentmanagementsystem.aopaspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SelfInvocationLogging {

    // Self Invocation Problem
    // GET http://localhost:8080/self-invocation
    @Around("execution(* com.example.studentmanagementsystem.service.SelfInvocationProblem.*(..)) || execution(* com.example.studentmanagementsystem.service.SelfInvocationHelperService.*(..))")
    public Object testSelfInvocation(ProceedingJoinPoint joinPoint) throws Throwable {

        System.out.println("AOP Advice Triggered: "
                + joinPoint.getSignature().getName());

        return joinPoint.proceed();
    }

}
