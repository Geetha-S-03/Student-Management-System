package com.example.studentmanagementsystem.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"id","name","dep","college"})
public class StudentResponseDTO {
    private int id;
    private String name;
    private String dep;
    private String college;
    public void setId(int id){
        this.id=id;
    }
    public int getId(){
        return id;
    }
    public void setName(String name){
        this.name=name;
    }

    public String getName(){
        return name;
    }
   public void setDep(String dep){
        this.dep=dep;
    }
    public String getDep(){
        return dep;
    }
    public void setCollege(String college){
        this.college=college;
    }
    public String getCollege() {
        return college;
    }
}
