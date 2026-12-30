
package com.example.studentmanagementsystem.aopaspect;

import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.JoinPoint;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

    // GET http://localhost:8080/student/count/CSE
    @Before("execution(* com.example.studentmanagementsystem.service.StudentService.*(..))")
    public void logBefore() {
        System.out.println("LoggingAspect Executed");
        System.out.println("Before: StudentService method is executing");
    }

    // GET http://localhost:8080/student/count/CSE
    @After("execution(* com.example.studentmanagementsystem.service.StudentService.*(..))")
    public void logAfter() {
        System.out.println("After: StudentService method execution completed");
    }

    // GET http://localhost:8080/student/count/CSE
    @AfterReturning("execution(* com.example.studentmanagementsystem.service.StudentService.*(..))")
    public void logAfterReturning() {
        System.out.println("AfterReturning: StudentService method executed successfully");
    }

    // GET http://localhost:8080/student/99999
    @AfterThrowing("execution(* com.example.studentmanagementsystem.service.StudentService.*(..))")
    public void logAfterThrowing() {
        System.out.println("AfterThrowing: StudentService method failed");
    }

    // GET http://localhost:8080/student/count/CSE
    @Around("execution(* com.example.studentmanagementsystem.service.StudentService.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {

        System.out.println("Around: Before target method");

        Object result = joinPoint.proceed();

        System.out.println("Around: After target method");

        return result;
    }

    // PointCut: Only for countByDep method
    // GET http://localhost:8080/student/count/CSE
    @Before("execution(long com.example.studentmanagementsystem.service.StudentService.countByDep(String))")
    public void logPointcutBefore() {
        System.out.println("AOP: countByDep() method is executing");
    }

    // For all methods in StudentService class
    // GET http://localhost:8080/student/count/CSE
    @Before("within(com.example.studentmanagementsystem.service.StudentService)")
    public void logWithin() {
        System.out.println("AOP: StudentService class method executed");
    }

    // Runtime argument should be String
    // GET http://localhost:8080/student/count/CSE
    @Before("within(com.example.studentmanagementsystem.service.StudentService) && args(String)")
    public void logStringArgument() {
        System.out.println("AOP: String argument received");
    }

    // Method-level @Transactional annotation
    // GET http://localhost:8080/student/count/CSE
    // This triggers only if the matched service method has @Transactional
    @Before("@annotation(org.springframework.transaction.annotation.Transactional)")
    public void logTransactionalMethod() {
        System.out.println("AOP: Transactional method executed");
    }

    // Class-level @Service annotation
    // GET http://localhost:8080/student/count/CSE
    @Before("@within(org.springframework.stereotype.Service)")
    public void logServiceClass() {
        System.out.println("AOP: Service annotated class method executed");
    }

    // Check proxy object
    // GET http://localhost:8080/student/count/CSE
    @Before("this(com.example.studentmanagementsystem.service.StudentService)")
    public void logThisStudentService() {
        System.out.println("AOP: StudentService proxy matched");
    }

    // Check original target object
    // GET http://localhost:8080/student/count/CSE
    @Before("target(com.example.studentmanagementsystem.service.StudentService)")
    public void logTargetStudentService() {
        System.out.println("AOP: Original StudentService object matched");
    }

    // Check whether argument object's class has @Entity
    // PUT http://localhost:8080/student/2
    @Before("within(com.example.studentmanagementsystem.service.StudentService) && @args(*, jakarta.persistence.Entity)")
    public void logEntityArgument() {
        System.out.println("AOP: Entity annotated argument received");
    }

    // Select Spring bean by bean name
    // GET http://localhost:8080/student/count/CSE
    @Before("bean(studentService)")
    public void logStudentService() {
        System.out.println("StudentService bean matched");
    }

    // Combining Pointcuts: &&
    // GET http://localhost:8080/student/count/CSE
    @Before("execution(* com.example.studentmanagementsystem.service.StudentService.*(..)) && args(String)")
    public void logStringMethods() {
        System.out.println("StudentService method with String argument");
    }

    // Combining Pointcuts: ||
    // GET http://localhost:8080/student/count/CSE
    // Also matches methods with Integer arguments, if applicable
    @Before("execution(* com.example.studentmanagementsystem.service.StudentService.*(..)) && (args(String) || args(Integer))")
    public void logStringOrInteger() {
        System.out.println("AOP: String or Integer argument received");
    }

    // Combining Pointcuts: !
    // GET http://localhost:8080/student/2
    @Before("execution(* com.example.studentmanagementsystem.service.StudentService.*(..)) && !args(String)")
    public void logNonStringArguments() {
        System.out.println("AOP: Non-String argument received");
    }

    // Named Pointcut
    /*
       @Pointcut -> Common condition-ah define pannum.
       studentServiceMethods() -> Andha condition-oda name.
    */

    // GET http://localhost:8080/student/count/CSE
    @Pointcut("execution(* com.example.studentmanagementsystem.service.StudentService.*(..))")
    public void studentServiceMethods() {
    }

    // GET http://localhost:8080/student/count/CSE
    @Before("studentServiceMethods()")
    public void logNamedBefore() {
        System.out.println("Before Named Pointcut");
    }

    // GET http://localhost:8080/student/count/CSE
    @After("studentServiceMethods()")
    public void logNamedAfter() {
        System.out.println("After Named Pointcut");
    }

    // GET http://localhost:8080/student/count/CSE
    @AfterReturning("studentServiceMethods()")
    public void logNamedAfterReturning() {
        System.out.println("AfterReturning: Named Pointcut");
    }

    // GET http://localhost:8080/student/99999
    @AfterThrowing("studentServiceMethods()")
    public void logNamedAfterThrowing() {
        System.out.println("AfterThrowing Named: StudentService method failed");
    }

    // GET http://localhost:8080/student/count/CSE
    @Around("studentServiceMethods()")
    public Object logNamedAround(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("Around: Before target method");

        Object result = joinPoint.proceed();

        System.out.println("Around: After target method");
        return result;
    }

    // Advanced Advice

    // Getting the current executing method name
    // GET http://localhost:8080/student/count/CSE
    @Before("studentServiceMethods()")
    public void logMethodName(JoinPoint jointPoint) {
        System.out.println("Method Name: " + jointPoint.getSignature().getName());
    }

    // Get method arguments
    // GET http://localhost:8080/student/count/CSE
    @Before("studentServiceMethods()")
    public void logMethodArguments(JoinPoint joinPoint) {
        System.out.println("Method Arguments: " + java.util.Arrays.toString(joinPoint.getArgs()));
    }

    // Target object || Original object
    // GET http://localhost:8080/student/count/CSE
    @Before("studentServiceMethods()")
    public void logTarget(JoinPoint joinPoint) {
        System.out.println("Target Object: " + joinPoint.getTarget());
    }

    // Proxy object
    // GET http://localhost:8080/student/count/CSE
    @Before("studentServiceMethods()")
    public void logProxyObject(JoinPoint joinPoint) {
        System.out.println("Proxy Object: " + joinPoint.getThis());
    }

    // ProceedingJoinPoint
    // GET http://localhost:8080/student/count/CSE
    @Around("studentServiceMethods()")
    public Object logAroundProceed(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        System.out.println("Before Target");

        Object result = proceedingJoinPoint.proceed();

        System.out.println("After target method");
        return result;
    }

    // Capture the returned value and print it in console
    // GET http://localhost:8080/student/count/CSE
    @AfterReturning(pointcut = "studentServiceMethods()", returning = "result")
    public void logReturnedValue(Object result) {
        System.out.println("Returned Value: " + result);
    }

    // Display exception message
    // GET http://localhost:8080/student/99999
    @AfterThrowing(
            pointcut = "studentServiceMethods()",
            throwing = "exception"
    )
    public void logException(Exception exception) {
        System.out.println("Exception occurred: " + exception.getMessage());
    }
}
