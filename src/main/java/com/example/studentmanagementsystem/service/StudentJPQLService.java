
package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.repository.StudentJPQLRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentJPQLService {

    private final StudentJPQLRepository studentJPQLRepository;

    public StudentJPQLService(StudentJPQLRepository studentJPQLRepository) {
        this.studentJPQLRepository = studentJPQLRepository;
    }

    // 1. Fetch all students
    public List<Student> getAllStudents() {
        return studentJPQLRepository.getAllStudentsJPQL();
    }

    // 2. Fetch students by department
    public List<Student> getStudentsByDepartment(String department) {
        return studentJPQLRepository.getStudentsByDepartment(department);
    }

    // 3. Department-wise student count
    public List<Object[]> getDepartmentWiseCount() {
        return studentJPQLRepository.getDepartmentWiseCount();
    }

    // 4. Departments having more than 2 students
    public List<Object[]> getDepartmentsWithMoreThanTwoStudents() {
        return studentJPQLRepository.getDepartmentsWithMoreThanTwoStudents();
    }

    // 5. Department count in descending order
    public List<Object[]> getDepartmentWiseCountDesc() {
        return studentJPQLRepository.getDepartmentWiseCountDesc();
    }

    // 6. Sum of all student IDs
    public Long getTotalStudentIdSum() {
        return studentJPQLRepository.getTotalStudentIdSum();
    }

    // 7. Departments having exactly 2 students
    public List<Object[]> getDepartmentsWithExactlyTwoStudents() {
        return studentJPQLRepository.getDepartmentsWithExactlyTwoStudents();
    }

    // 8. Departments having fewer than 3 students
    public List<Object[]> getDepartmentsWithLessThanThreeStudents() {
        return studentJPQLRepository.getDepartmentsWithLessThanThreeStudents();
    }

    // 9. College-wise student count
    public List<Object[]> getCollegeWiseCount() {
        return studentJPQLRepository.getCollegeWiseCount();
    }

    // 10. Colleges having more than 5 students
    public List<Object[]> getCollegesWithMoreThanFiveStudents() {
        return studentJPQLRepository.getCollegesWithMoreThanFiveStudents();
    }

    // 11. Minimum ID by department
    public List<Object[]> getMinimumIdByDepartment() {
        return studentJPQLRepository.getMinimumIdByDepartment();
    }

    // 12. Maximum ID by department
    public List<Object[]> getMaximumIdByDepartment() {
        return studentJPQLRepository.getMaximumIdByDepartment();
    }

    // 13. Sum of IDs by department
    public List<Object[]> getSumOfIdsByDepartment() {
        return studentJPQLRepository.getSumOfIdsByDepartment();
    }

    // 14. Average ID by department
    public List<Object[]> getAverageIdByDepartment() {
        return studentJPQLRepository.getAverageIdByDepartment();
    }

    // 15. Departments having average ID greater than 10
    public List<Object[]> getDepartmentsWithAverageIdGreaterThanTen() {
        return studentJPQLRepository.getDepartmentsWithAverageIdGreaterThanTen();
    }

    // 16. Departments whose maximum ID is greater than 15
    public List<Object[]> getDepartmentsWithMaximumIdGreaterThanFifteen() {
        return studentJPQLRepository.getDepartmentsWithMaximumIdGreaterThanFifteen();
    }

    // 17. Departments whose minimum ID is greater than 5
    public List<Object[]> getDepartmentsWithMinimumIdGreaterThanFive() {
        return studentJPQLRepository.getDepartmentsWithMinimumIdGreaterThanFive();
    }

    // 18. College and department combination-wise count
    public List<Object[]> getCollegeAndDepartmentWiseCount() {
        return studentJPQLRepository.getCollegeAndDepartmentWiseCount();
    }
}
