
package com.example.studentmanagementsystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/student")
    public ArrayList<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping("/student")
    public ArrayList<Student> addStudent(@RequestBody ArrayList<Student> s) {
        return studentService.addStudents(s);
    }


    @PutMapping("/student/{id}")
    public Student updateStudent(@PathVariable int id,
                                 @RequestBody Student updateStudent) {
        return studentService.updateStudent(id, updateStudent);
    }
    @DeleteMapping("/student/{id}")
    public String deleteStudent(@PathVariable int id) {
        return studentService.deleteStudent(id);
    }

   /* @GetMapping("/hello")
    public String sayHello() {
        return "Hello! Welcome to Spring Boot";
    }*/

    /* @GetMapping("/student")
     public Student getStudent(){
         Student s=new Student("Geetha","CSEA","KSRCT");
         return s;
     }*/

    /*  @PostMapping("/student")
    public Student addStudent(@RequestBody Student s){
        return s;
    }*/


}
