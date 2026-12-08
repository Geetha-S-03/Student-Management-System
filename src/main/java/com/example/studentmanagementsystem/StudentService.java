
package com.example.studentmanagementsystem;

import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();
    public ArrayList<Student> addStudents(ArrayList<Student> newStudents) {
        students.addAll(newStudents);
        return students;
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public Student updateStudent(int id, Student updatedStudent) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(updatedStudent.getName());
                s.setDep(updatedStudent.getDep());
                s.setCollege(updatedStudent.getCollege());
                return s;
            }
        }
        return null;
    }

    public String deleteStudent(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.remove(i);
                return "Student Deleted Successfully";
            }
        }
        return "Students Not found";
    }
}
