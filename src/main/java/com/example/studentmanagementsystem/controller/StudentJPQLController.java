
package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.service.StudentJPQLService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentJPQLController {

    private final StudentJPQLService studentJPQLService;

    public StudentJPQLController(StudentJPQLService studentJPQLService) {
        this.studentJPQLService = studentJPQLService;
    }

    // 1. Fetch all students
    // URL: GET http://localhost:8080/jpql/student
    @GetMapping("/jpql/student")
    public List<Student> getAllStudents() {
        return studentJPQLService.getAllStudents();
    }

    // 2. Fetch students by department
    // URL: GET http://localhost:8080/jpql/student/department/CSE
    @GetMapping("/jpql/student/department/{department}")
    public List<Student> getStudentsByDepartment(
            @PathVariable String department) {
        return studentJPQLService.getStudentsByDepartment(department);
    }

    // 3. Department-wise student count using GROUP BY
    // URL: GET http://localhost:8080/jpql/student/department/count
    @GetMapping("/jpql/student/department/count")
    public List<Object[]> getDepartmentWiseCount() {
        return studentJPQLService.getDepartmentWiseCount();
    }

    // 4. Departments having more than 2 students using HAVING
    // URL: GET http://localhost:8080/jpql/student/department/above-two
    @GetMapping("/jpql/student/department/above-two")
    public List<Object[]> getDepartmentsWithMoreThanTwoStudents() {
        return studentJPQLService.getDepartmentsWithMoreThanTwoStudents();
    }

    // 5. Department count in descending order
    // URL: GET http://localhost:8080/jpql/student/department/count/desc
    @GetMapping("/jpql/student/department/count/desc")
    public List<Object[]> getDepartmentWiseCountDesc() {
        return studentJPQLService.getDepartmentWiseCountDesc();
    }

    // 6. Calculate sum of all student IDs
    // URL: GET http://localhost:8080/jpql/student/id/sum
    @GetMapping("/jpql/student/id/sum")
    public Long getTotalStudentIdSum() {
        return studentJPQLService.getTotalStudentIdSum();
    }

    // 7. Departments having exactly 2 students
    // URL: GET http://localhost:8080/jpql/student/department/exactly-two
    @GetMapping("/jpql/student/department/exactly-two")
    public List<Object[]> getDepartmentsWithExactlyTwoStudents() {
        return studentJPQLService.getDepartmentsWithExactlyTwoStudents();
    }

    // 8. Departments having fewer than 3 students
    // URL: GET http://localhost:8080/jpql/student/department/less-than-three
    @GetMapping("/jpql/student/department/less-than-three")
    public List<Object[]> getDepartmentsWithLessThanThreeStudents() {
        return studentJPQLService.getDepartmentsWithLessThanThreeStudents();
    }

    // 9. College-wise student count
    // URL: GET http://localhost:8080/jpql/student/college/count
    @GetMapping("/jpql/student/college/count")
    public List<Object[]> getCollegeWiseCount() {
        return studentJPQLService.getCollegeWiseCount();
    }

    // 10. Colleges having more than 5 students
    // URL: GET http://localhost:8080/jpql/student/college/above-five
    @GetMapping("/jpql/student/college/above-five")
    public List<Object[]> getCollegesWithMoreThanFiveStudents() {
        return studentJPQLService.getCollegesWithMoreThanFiveStudents();
    }

    // 11. Minimum student ID in each department
    // URL: GET http://localhost:8080/jpql/student/department/min-id
    @GetMapping("/jpql/student/department/min-id")
    public List<Object[]> getMinimumIdByDepartment() {
        return studentJPQLService.getMinimumIdByDepartment();
    }

    // 12. Maximum student ID in each department
    // URL: GET http://localhost:8080/jpql/student/department/max-id
    @GetMapping("/jpql/student/department/max-id")
    public List<Object[]> getMaximumIdByDepartment() {
        return studentJPQLService.getMaximumIdByDepartment();
    }

    // 13. Sum of student IDs in each department
    // URL: GET http://localhost:8080/jpql/student/department/sum-id
    @GetMapping("/jpql/student/department/sum-id")
    public List<Object[]> getSumOfIdsByDepartment() {
        return studentJPQLService.getSumOfIdsByDepartment();
    }

    // 14. Average student ID in each department
    // URL: GET http://localhost:8080/jpql/student/department/average-id
    @GetMapping("/jpql/student/department/average-id")
    public List<Object[]> getAverageIdByDepartment() {
        return studentJPQLService.getAverageIdByDepartment();
    }

    // 15. Departments having average student ID greater than 10
    // URL: GET http://localhost:8080/jpql/student/department/average-above-ten
    @GetMapping("/jpql/student/department/average-above-ten")
    public List<Object[]> getDepartmentsWithAverageIdGreaterThanTen() {
        return studentJPQLService.getDepartmentsWithAverageIdGreaterThanTen();
    }

    // 16. Departments whose maximum student ID is greater than 15
    // URL: GET http://localhost:8080/jpql/student/department/max-above-fifteen
    @GetMapping("/jpql/student/department/max-above-fifteen")
    public List<Object[]> getDepartmentsWithMaximumIdGreaterThanFifteen() {
        return studentJPQLService.getDepartmentsWithMaximumIdGreaterThanFifteen();
    }

    // 17. Departments whose minimum student ID is greater than 5
    // URL: GET http://localhost:8080/jpql/student/department/min-above-five
    @GetMapping("/jpql/student/department/min-above-five")
    public List<Object[]> getDepartmentsWithMinimumIdGreaterThanFive() {
        return studentJPQLService.getDepartmentsWithMinimumIdGreaterThanFive();
    }

    // 18. College and department combination-wise student count
    // URL: GET http://localhost:8080/jpql/student/college/department/count
    @GetMapping("/jpql/student/college/department/count")
    public List<Object[]> getCollegeAndDepartmentWiseCount() {
        return studentJPQLService.getCollegeAndDepartmentWiseCount();
    }
}
