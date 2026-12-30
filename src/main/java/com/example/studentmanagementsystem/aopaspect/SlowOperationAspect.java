
package com.example.studentmanagementsystem.aopaspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
public class SlowOperationAspect {

    private static final Logger log =
            LoggerFactory.getLogger(SlowOperationAspect.class);

    // GET http://localhost:8080/student/count/CSE
    @Around("execution(* com.example.studentmanagementsystem.service.StudentService.*(..))")
    public Object calculateExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        long executionTime = end - start;

        log.info("Method: {}", joinPoint.getSignature().getName());
        log.info("Execution Time: {} ms", executionTime);

        if (executionTime > 1000) {
            log.warn("Slow operation detected! Method: {}, Execution Time: {} ms",
                    joinPoint.getSignature().getName(), executionTime);
        }

        return result;
    }
}
