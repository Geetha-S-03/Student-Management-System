
package com.example.studentmanagementsystem.repository;
import java.util.*;
import com.example.studentmanagementsystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
//JpaRepository->supports crud operations
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    //Spring Data JPA automatic-ah understand pannikkum.
        List<Student> findByDep(String dep);
    List<Student> findByName(String name);
    List<Student> findByCollege(String college);

    // 2. AND / OR conditions
    List<Student> findByDepAndCollege(String dep, String college);
    List<Student> findByDepOrCollege(String dep, String college);

    // 3. NOT / EQUALS
    List<Student> findByDepNot(String dep);
    List<Student> findByDepEquals(String dep);

    // 4. String matching
    List<Student> findByNameContaining(String name);
    List<Student> findByNameStartingWith(String name);
    List<Student> findByNameEndingWith(String name);
    List<Student> findByNameLike(String name);
    List<Student> findByNameIgnoreCase(String name);

    // 5. NULL checking
    List<Student> findByCollegeIsNull();
    List<Student> findByCollegeIsNotNull();

    // 6. Sorting
    List<Student> findByDepOrderByNameAsc(String dep);
    List<Student> findByDepOrderByNameDesc(String dep);

    // 7. Limiting results
    List<Student> findTop3ByDep(String dep);
    Student findFirstByName(String name);

    // 8. Count and existence
    long countByDep(String dep);
    boolean existsByDep(String dep);

    // 9. Delete
    long deleteByDep(String dep);


}
