package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.service.StudentPaginationService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pagination")
public class StudentPaginationController {
    private final StudentPaginationService studentPaginationService;

    public StudentPaginationController(StudentPaginationService studentPaginationService) {
        this.studentPaginationService = studentPaginationService;
    }

    //URL: http://localhost:8080/pagination/students?page=0&size=5
    @GetMapping("/students")
    public Page<Student> getStudents(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        return studentPaginationService.getStudentsWithPagination(page, size);
    }

    //URL: http://localhost:8080/pagination/students/sort/depasc/namedesc?page=0&size=5
    @GetMapping("/students/sort/depasc/namedesc")
    public Page<Student> getStudentSortBydepAndName(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
        return studentPaginationService.getStudentSortBydepAndName(page, size);
    }

    //URL: http://localhost:8080/pagination/students/sort?page=0&size:10&field=dep&direction=asc
    @GetMapping("/students/sort")
    public Page<Student> getStudentSorted(
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String field, @RequestParam(defaultValue = "asc") String direction) {
        return studentPaginationService.getStudentsSorted(page, size, field, direction);
    }

    //Sort Before pagination
//URL:http://localhost:8080/pagination/students/global-sort?page=0&size=5&field=name&direction=asc
    @GetMapping("/students/global-sort")
    public Page<Student> getAllStudentsSortedBeforePagination(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5")
    int size, @RequestParam(defaultValue = "name") String field, @RequestParam(defaultValue = "asc") String direction) {
        return studentPaginationService.getAllStudentsSortedBeforePagination(page, size, field, direction);
    }

    //Sort After pagination
    //URL:http://localhost:8080/pagination/students/page-sort?page=0&size=10&direction=asc
    @GetMapping("/students/page-sort")
    public Page<Student> getStudentsSortedWithinPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "asc") String direction) {

        return studentPaginationService
                .getStudentsSortedWithinpage(page, size, direction);
    }
}
