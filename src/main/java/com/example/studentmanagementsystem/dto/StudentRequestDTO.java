package com.example.studentmanagementsystem.dto;
import jakarta.validation.constraints.*;

public class StudentRequestDTO {
    @NotBlank(message = "Student name cannot be empty or blank")
    @Size(min = 3, max = 30,
            message = "Student name must contain 3 to 30 characters")
    @Pattern(
            regexp = "^[a-zA-Z ]+$",
            message = "Student name can contain only alphabets and spaces"
    )
    private String name;//Rule defining only

    @NotBlank(message = "Department cannot be empty or blank")
    private String dep;
    @NotBlank(message = "College name cannot be empty or blank")
    private String college;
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
