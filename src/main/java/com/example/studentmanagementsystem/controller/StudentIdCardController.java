
package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.entity.StudentIdCard;
import com.example.studentmanagementsystem.service.StudentIdCardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/studentidcard")
public class StudentIdCardController {

    private final StudentIdCardService studentIdCardService;

    public StudentIdCardController(StudentIdCardService studentIdCardService) {
        this.studentIdCardService = studentIdCardService;
    }

    // POST - Save Single ID Card
    // URL: http://localhost:8080/studentidcard
    @PostMapping
    public StudentIdCard saveIdCard(@RequestBody StudentIdCard studentIdCard) {
        return studentIdCardService.saveIdCard(studentIdCard);
    }

    // POST - Save Multiple ID Cards
    // URL: http://localhost:8080/studentidcard/multiple
    @PostMapping("/multiple")
    public List<StudentIdCard> saveMultipleIdCards(
            @RequestBody List<StudentIdCard> studentIdCards) {

        return studentIdCards.stream()
                .map(studentIdCardService::saveIdCard)
                .toList();
    }

    // GET - Get All ID Cards
    // URL: http://localhost:8080/studentidcard
    @GetMapping
    public List<StudentIdCard> getAllIdCards() {
        return studentIdCardService.getAllIdCards();
    }

    // GET BY ID
    // URL: http://localhost:8080/studentidcard/1
    @GetMapping("/{id}")
    public StudentIdCard getIdCardById(@PathVariable int id) {
        return studentIdCardService.getIdCardById(id);
    }

    // PUT - Update ID Card
    // URL: http://localhost:8080/studentidcard/1
    @PutMapping("/{id}")
    public StudentIdCard updateIdCard(
            @PathVariable int id,
            @RequestBody StudentIdCard updatedCard) {

        return studentIdCardService.updateIdCard(id, updatedCard);
    }

    // DELETE - Delete ID Card
    // URL: http://localhost:8080/studentidcard/1
    @DeleteMapping("/{id}")
    public String deleteIdCard(@PathVariable int id) {
        return studentIdCardService.deleteIdCard(id);

    }

}
