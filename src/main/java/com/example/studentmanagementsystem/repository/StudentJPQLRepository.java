
package com.example.studentmanagementsystem.repository;

import com.example.studentmanagementsystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentJPQLRepository extends JpaRepository<Student, Integer> {

    // 1. Fetch all students
    @Query("SELECT s FROM Student s")
    List<Student> getAllStudentsJPQL();

    // 2. Fetch students by department
    @Query("SELECT s FROM Student s WHERE s.dep = :department")
    List<Student> getStudentsByDepartment(@Param("department") String department);

    // 3. Department-wise student count
    @Query("SELECT s.dep, COUNT(s) FROM Student s GROUP BY s.dep")
    List<Object[]> getDepartmentWiseCount();

    // 4. Departments having more than 2 students
    @Query("SELECT s.dep, COUNT(s) FROM Student s GROUP BY s.dep HAVING COUNT(s) > 2")
    List<Object[]> getDepartmentsWithMoreThanTwoStudents();

    // 5. Department count in descending order
    @Query("SELECT s.dep, COUNT(s) FROM Student s GROUP BY s.dep ORDER BY COUNT(s) DESC")
    List<Object[]> getDepartmentWiseCountDesc();

    // 6. Sum of all student IDs
    @Query("SELECT SUM(s.id) FROM Student s")
    Long getTotalStudentIdSum();

    // 7. Departments having exactly 2 students
    @Query("SELECT s.dep, COUNT(s) FROM Student s GROUP BY s.dep HAVING COUNT(s) = 2")
    List<Object[]> getDepartmentsWithExactlyTwoStudents();

    // 8. Departments having fewer than 3 students
    @Query("SELECT s.dep, COUNT(s) FROM Student s GROUP BY s.dep HAVING COUNT(s) < 3")
    List<Object[]> getDepartmentsWithLessThanThreeStudents();

    // 9. College-wise student count
    @Query("SELECT s.college, COUNT(s) FROM Student s GROUP BY s.college")
    List<Object[]> getCollegeWiseCount();

    // 10. Colleges having more than 5 students
    @Query("SELECT s.college, COUNT(s) FROM Student s GROUP BY s.college HAVING COUNT(s) > 5")
    List<Object[]> getCollegesWithMoreThanFiveStudents();

    // 11. Minimum student ID in each department
    @Query("SELECT s.dep, MIN(s.id) FROM Student s GROUP BY s.dep")
    List<Object[]> getMinimumIdByDepartment();

    // 12. Maximum student ID in each department
    @Query("SELECT s.dep, MAX(s.id) FROM Student s GROUP BY s.dep")
    List<Object[]> getMaximumIdByDepartment();

    // 13. Sum of student IDs in each department
    @Query("SELECT s.dep, SUM(s.id) FROM Student s GROUP BY s.dep")
    List<Object[]> getSumOfIdsByDepartment();

    // 14. Average student ID in each department
    @Query("SELECT s.dep, AVG(s.id) FROM Student s GROUP BY s.dep")
    List<Object[]> getAverageIdByDepartment();

    // 15. Departments having average ID greater than 10
    @Query("SELECT s.dep, AVG(s.id) FROM Student s GROUP BY s.dep HAVING AVG(s.id) > 10")
    List<Object[]> getDepartmentsWithAverageIdGreaterThanTen();

    // 16. Departments whose maximum ID is greater than 15
    @Query("SELECT s.dep, MAX(s.id) FROM Student s GROUP BY s.dep HAVING MAX(s.id) > 15")
    List<Object[]> getDepartmentsWithMaximumIdGreaterThanFifteen();

    // 17. Departments whose minimum ID is greater than 5
    @Query("SELECT s.dep, MIN(s.id) FROM Student s GROUP BY s.dep HAVING MIN(s.id) > 5")
    List<Object[]> getDepartmentsWithMinimumIdGreaterThanFive();

    // 18. College and department combination-wise student count
    @Query("SELECT s.college, s.dep, COUNT(s) FROM Student s GROUP BY s.college, s.dep")
    List<Object[]> getCollegeAndDepartmentWiseCount();
}
