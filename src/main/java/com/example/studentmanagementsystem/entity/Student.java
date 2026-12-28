
package com.example.studentmanagementsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@Entity
@Table(name = "student")
@JsonPropertyOrder({"id", "name", "dep", "college"})
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String dep;
    private String college;
    private String city;

    public Student() {
    }


    public Student(String name, String dep, String college) {
        this.name = name;
        this.dep = dep;
        this.college = college;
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
}
