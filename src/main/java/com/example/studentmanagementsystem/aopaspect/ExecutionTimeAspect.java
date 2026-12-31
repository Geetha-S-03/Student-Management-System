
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
public class ExecutionTimeAspect {

    private static final Logger performanceLog =
            LoggerFactory.getLogger("PERFORMANCE");

    // GET http://localhost:8080/student/count/CSE

    @Around("execution(* com.example.studentmanagementsystem.service.*.*(..))")
    public Object calculateExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        performanceLog.info("ExecutionTimeAspect Started");

            String className=joinPoint.getTarget().getClass().getSimpleName();
            String methodName=joinPoint.getSignature().getName();
            String timestamp=java.time.LocalDateTime.now().toString();
            String status="SUCCESS";
            String exceptionDetails="N/A";

        long start = System.nanoTime();
        Object result=null;
        try {
             result = joinPoint.proceed();
        }
        catch(Throwable ex){
            status="FAILED";
            exceptionDetails=ex.getMessage();
            throw ex;

        }
        finally {
            long end = System.nanoTime();

            long executionTime = (end - start)/1_000_000;
            performanceLog.info(
                    "\nTimestamp: {} \nClass: {} \nMethod: {} \nStatus: {} \nExecution Time: {} ms \nException: {}",
                    timestamp, className, methodName, status, executionTime, exceptionDetails
            );
        }


        return result;
    }
}
