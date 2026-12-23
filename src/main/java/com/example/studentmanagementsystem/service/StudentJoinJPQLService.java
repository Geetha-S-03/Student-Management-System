
package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.repository.StudentJoinJPQLRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentJoinJPQLService {

    private final StudentJoinJPQLRepository repository;

    public StudentJoinJPQLService(StudentJoinJPQLRepository repository) {
        this.repository = repository;
    }

    // 1. INNER JOIN
    public List<Object[]> getInnerJoin() {
        return repository.getInnerJoin();
    }

    // 2. LEFT JOIN
    public List<Object[]> getLeftJoin() {
        return repository.getLeftJoin();
    }

    // 3. RIGHT JOIN
    public List<Object[]> getRightJoin() {
        return repository.getRightJoin();
    }

    // 4. CROSS JOIN
    public List<Object[]> getCrossJoin() {
        return repository.getCrossJoin();
    }

    // 5. JOIN with WHERE condition
    public List<Object[]> getJoinByDepartment(String department) {
        return repository.getJoinByDepartment(department);
    }

    // 7. GROUP BY
    public List<Object[]> getStudentCountByDepartment() {
        return repository.getStudentCountByDepartment();
    }

    // 8. GROUP BY + HAVING
    public List<Object[]> getDepartmentsByMinimumCount(long minimumCount) {
        return repository.getDepartmentsByMinimumCount(minimumCount);
    }
}
