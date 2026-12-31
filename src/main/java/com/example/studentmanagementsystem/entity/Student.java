
package com.example.studentmanagementsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@Entity
@Table(name = "student")
@JsonPropertyOrder({"id", "name", "dep", "college","email"})
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String dep;
    private String college;
    private String email;

    public Student() {
    }


    public Student(String name, String dep, String college,String email) {
        this.name = name;
        this.dep = dep;
        this.college = college;
        this.email=email;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDep() {
        return dep;
    }

    public String getCollege() {
        return college;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {

        this.name = name;
    }

    public void setDep(String dep) {

        this.dep = dep;
    }
    public void setCollege(String college) {
        this.college = college;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}