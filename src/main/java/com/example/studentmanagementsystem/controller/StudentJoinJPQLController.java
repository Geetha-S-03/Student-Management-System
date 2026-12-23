
package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.service.StudentJoinJPQLService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentJoinJPQLController {

    private final StudentJoinJPQLService service;

    public StudentJoinJPQLController(StudentJoinJPQLService service) {
        this.service = service;
    }

    // 1. INNER JOIN
    // GET: http://localhost:8080/student/studentidcard/join/inner
    @GetMapping("/student/studentidcard/join/inner")
    public List<Object[]> innerJoin() {
        return service.getInnerJoin();
    }

    // 2. LEFT JOIN
    // GET: http://localhost:8080/student/studentidcard/join/left
    @GetMapping("/student/studentidcard/join/left")
    public List<Object[]> leftJoin() {
        return service.getLeftJoin();
    }

    // 3. RIGHT JOIN
    // GET: http://localhost:8080/student/studentidcard/join/right
    @GetMapping("/student/studentidcard/join/right")
    public List<Object[]> rightJoin() {
        return service.getRightJoin();
    }

    // 4. CROSS JOIN
    // GET: http://localhost:8080/student/studentidcard/join/cross
    @GetMapping("/student/studentidcard/join/cross")
    public List<Object[]> crossJoin() {
        return service.getCrossJoin();
    }

    // 5. JOIN + WHERE
    // GET: http://localhost:8080/student/studentidcard/join/department/CSE
    @GetMapping("/student/studentidcard/join/department/{department}")
    public List<Object[]> joinByDepartment(
            @PathVariable String department) {
        return service.getJoinByDepartment(department);
    }

    // 7. GROUP BY
    // GET: http://localhost:8080/jpql/student/group-by/department
    @GetMapping("/jpql/student/group-by/department")
    public List<Object[]> getStudentCountByDepartment() {
        return service.getStudentCountByDepartment();
    }

    // 8. GROUP BY + HAVING
    // GET: http://localhost:8080/jpql/student/group-by/having/2
    @GetMapping("/jpql/student/group-by/having/{minimumCount}")
    public List<Object[]> getDepartmentsByMinimumCount(
            @PathVariable long minimumCount) {
        return service.getDepartmentsByMinimumCount(minimumCount);
    }
}
