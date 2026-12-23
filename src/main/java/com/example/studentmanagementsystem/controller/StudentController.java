
package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ================= BUILT-IN METHODS =================

    // GET http://localhost:8080/student
    @GetMapping("/student")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // GET http://localhost:8080/student/2
    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable int id) {
        return studentService.getStudentById(id);
    }

    // POST http://localhost:8080/student
    @PostMapping("/student")
    public List<Student> addStudent(@RequestBody List<Student> s) {
        return studentService.addStudents(s);
    }

    // PUT http://localhost:8080/student/2
    @PutMapping("/student/{id}")
    public Student updateStudent(
            @PathVariable int id,
            @RequestBody Student updateStudent) {
        return studentService.updateStudent(id, updateStudent);
    }

    // DELETE http://localhost:8080/student/2
    @DeleteMapping("/student/{id}")
    public String deleteStudent(@PathVariable int id) {
        return studentService.deleteStudent(id);
    }

    // DELETE http://localhost:8080/student
    @DeleteMapping("/student")
    public String deleteAllStudents() {
        return studentService.deleteAllStudents();
    }


    // ================= DERIVED QUERIES =================

    // 1. Filter based on Department
    // GET http://localhost:8080/student/department/CSE
    @GetMapping("/student/department/{dep}")
    public List<Student> getStudentsByDepartment(
            @PathVariable String dep) {
        return studentService.getStudentsByDepartment(dep);
    }

    // 2. Filter based on Name
    // GET http://localhost:8080/student/name/Priya
    @GetMapping("/student/name/{name}")
    public List<Student> getByName(@PathVariable String name) {
        return studentService.getByName(name);
    }

    // 3. Filter based on College
    // GET http://localhost:8080/student/college/KSRCT
    @GetMapping("/student/college/{college}")
    public List<Student> getByCollege(@PathVariable String college) {
        return studentService.getByCollege(college);
    }

    // 4. AND
    // GET http://localhost:8080/student/filter/and?dep=CSE&college=KSRCT
    @GetMapping("/student/filter/and")
    public List<Student> getByDepAndCollege(
            @RequestParam String dep,
            @RequestParam String college) {
        return studentService.getByDepAndCollege(dep, college);
    }

    // 5. OR
    // GET http://localhost:8080/student/filter/or?dep=CSE&college=KSRCT
    @GetMapping("/student/filter/or")
    public List<Student> getByDepOrCollege(
            @RequestParam String dep,
            @RequestParam String college) {
        return studentService.getByDepOrCollege(dep, college);
    }

    // 6. NOT
    // GET http://localhost:8080/student/department/not/CSE
    @GetMapping("/student/department/not/{dep}")
    public List<Student> getByDepNot(@PathVariable String dep) {
        return studentService.getByDepNot(dep);
    }

    // 7. Name Containing
    // GET http://localhost:8080/student/name/contains/ri
    @GetMapping("/student/name/contains/{name}")
    public List<Student> getByNameContaining(@PathVariable String name) {
        return studentService.getByNameContaining(name);
    }

    // 8. Name Starting With
    // GET http://localhost:8080/student/name/starts/Pr
    @GetMapping("/student/name/starts/{name}")
    public List<Student> getByNameStartingWith(@PathVariable String name) {
        return studentService.getByNameStartingWith(name);
    }

    // 9. Name Ending With
    // GET http://localhost:8080/student/name/ends/ya
    @GetMapping("/student/name/ends/{name}")
    public List<Student> getByNameEndingWith(@PathVariable String name) {
        return studentService.getByNameEndingWith(name);
    }

    // 10. Name Ignore Case
    // GET http://localhost:8080/student/name/ignore-case/priya
    @GetMapping("/student/name/ignore-case/{name}")
    public List<Student> getByNameIgnoreCase(@PathVariable String name) {
        return studentService.getByNameIgnoreCase(name);
    }

    // 11. College Is Null
    // GET http://localhost:8080/student/college/null
    @GetMapping("/student/college/null")
    public List<Student> getByCollegeIsNull() {
        return studentService.getByCollegeIsNull();
    }

    // 12. College Is Not Null
    // GET http://localhost:8080/student/college/not-null
    @GetMapping("/student/college/not-null")
    public List<Student> getByCollegeIsNotNull() {
        return studentService.getByCollegeIsNotNull();
    }

    // 13. Sorting Ascending
    // GET http://localhost:8080/student/department/CSE/sort/asc
    @GetMapping("/student/department/{dep}/sort/asc")
    public List<Student> getByDepOrderByNameAsc(@PathVariable String dep) {
        return studentService.getByDepOrderByNameAsc(dep);
    }

    // 14. Sorting Descending
    // GET http://localhost:8080/student/department/CSE/sort/desc
    @GetMapping("/student/department/{dep}/sort/desc")
    public List<Student> getByDepOrderByNameDesc(@PathVariable String dep) {
        return studentService.getByDepOrderByNameDesc(dep);
    }

    // 15. Limiting - Top 3
    // GET http://localhost:8080/student/top3/CSE
    @GetMapping("/student/top3/{dep}")
    public List<Student> getTop3ByDep(@PathVariable String dep) {
        return studentService.getTop3ByDep(dep);
    }

    // 16. Count By Department
    // GET http://localhost:8080/student/count/CSE
    @GetMapping("/student/count/{dep}")
    public long countByDep(@PathVariable String dep) {
        return studentService.countByDep(dep);
    }

    // 17. Exists By Department
    // GET http://localhost:8080/student/exists/CSE
    @GetMapping("/student/exists/{dep}")
    public boolean existsByDep(@PathVariable String dep) {
        return studentService.existsByDep(dep);
    }

    // 18. Delete By Department
    // DELETE http://localhost:8080/student/department/CSE
    @DeleteMapping("/student/department/{dep}")
    public String deleteByDep(@PathVariable String dep) {
        return studentService.deleteByDep(dep);
    }

}
