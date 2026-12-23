
package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.entity.StudentIdCard;
import com.example.studentmanagementsystem.repository.StudentIdCardRepository;
import com.example.studentmanagementsystem.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentIdCardService {

    private final StudentIdCardRepository studentIdCardRepository;
    private final StudentRepository studentRepository;

    public StudentIdCardService(
            StudentIdCardRepository studentIdCardRepository,
            StudentRepository studentRepository) {

        this.studentIdCardRepository = studentIdCardRepository;
        this.studentRepository = studentRepository;
    }

    // POST - Save ID Card using CascadeType.PERSIST
    public StudentIdCard saveIdCard(StudentIdCard studentIdCard) {

        return studentIdCardRepository.save(studentIdCard);
    }

    // GET - Get All ID Cards
    public List<StudentIdCard> getAllIdCards() {

        return studentIdCardRepository.findAll();
    }

    // GET - Get ID Card by ID
    public StudentIdCard getIdCardById(int id) {

        return studentIdCardRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("ID Card not found"));
    }

    // PUT - Update ID Card using CascadeType.MERGE
    public StudentIdCard updateIdCard(
            int id,
            StudentIdCard updatedCard) {

        StudentIdCard existingCard = getIdCardById(id);

        existingCard.setCardNumber(updatedCard.getCardNumber());

        existingCard.setStudent(updatedCard.getStudent());

        return studentIdCardRepository.save(existingCard);
    }

    // DELETE - Delete ID Card
    public String deleteIdCard(int id) {

        StudentIdCard existingCard = getIdCardById(id);

        studentIdCardRepository.delete(existingCard);

        return "ID Card deleted successfully";
    }

}
