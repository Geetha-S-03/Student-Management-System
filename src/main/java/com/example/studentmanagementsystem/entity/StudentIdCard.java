package com.example.studentmanagementsystem.entity;
import jakarta.persistence.*;
@Entity
@Table(name="student_id_card")
public class StudentIdCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String cardNumber;

    @OneToOne(cascade = {
            CascadeType.PERSIST,
            CascadeType.MERGE,
            CascadeType.REMOVE,
            CascadeType.REFRESH,
            CascadeType.DETACH,
            CascadeType.ALL
    })
   //cascade
    @JoinColumn(name = "student_id")  //both table match column join //ON c.student_id = s.id
    //Student → Namma create panna Java Entity class.
    // student → Object reference variable.
    // Idhu moolama Student details-ah access pannalam.
    private Student student;
    public StudentIdCard() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
