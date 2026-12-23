
package com.example.studentmanagementsystem.repository;

import com.example.studentmanagementsystem.entity.StudentIdCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentJoinJPQLRepository
        extends JpaRepository<StudentIdCard, Integer> {

    // 1. INNER JOIN
    @Query("""
        SELECT s, c
        FROM StudentIdCard c
        INNER JOIN c.student s
        ORDER BY s.id ASC
    """)
    List<Object[]> getInnerJoin();

    // 2. LEFT JOIN
    @Query("""
        SELECT c, s
        FROM StudentIdCard c
        LEFT JOIN c.student s
        ORDER BY c.id ASC
    """)
    List<Object[]> getLeftJoin();

    // 3. RIGHT JOIN
    @Query("""
        SELECT s, c
        FROM StudentIdCard c
        RIGHT JOIN c.student s
        ORDER BY s.id ASC
    """)
    List<Object[]> getRightJoin();

    // 4. CROSS JOIN
    @Query("""
        SELECT s, c
        FROM Student s, StudentIdCard c
        ORDER BY s.id ASC, c.id ASC
    """)
    List<Object[]> getCrossJoin();

    // 5. JOIN + WHERE
    @Query("""
        SELECT s, c
        FROM StudentIdCard c
        JOIN c.student s
        WHERE s.dep = :department
        ORDER BY s.id ASC
    """)
    List<Object[]> getJoinByDepartment(
            @Param("department") String department);


    // 7. GROUP BY - Department-wise student count
    @Query("""
        SELECT s.dep, COUNT(s.id)
        FROM Student s
        GROUP BY s.dep
        ORDER BY s.dep ASC
    """)
    List<Object[]> getStudentCountByDepartment();

    // 8. GROUP BY + HAVING
    @Query("""
        SELECT s.dep, COUNT(s.id)
        FROM Student s
        GROUP BY s.dep
        HAVING COUNT(s.id) >= :minimumCount
        ORDER BY COUNT(s.id) DESC
    """)
    List<Object[]> getDepartmentsByMinimumCount(
            @Param("minimumCount") long minimumCount);
}
