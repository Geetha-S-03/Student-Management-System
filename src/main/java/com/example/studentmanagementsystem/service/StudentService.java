
package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.exception.StudentNotFoundException;
import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class StudentService {

    private static final Logger log =
            LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository studentRepository;
    private final EmailService emailService;

    public StudentService(StudentRepository studentRepository,
                          EmailService emailService) {
        this.studentRepository = studentRepository;
        this.emailService = emailService;
    }

    // Common method to check records
    private List<Student> checkRecords(List<Student> students, String message) {

        if (students.isEmpty()) {
            throw new StudentNotFoundException(message);
        }

        return students;
    }

    // 1. Get Student By ID
    public Student getStudentById(int id) {

        log.info("Fetching student with ID: {}", id);

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with ID: " + id
                        )
                );
    }

    // 2. Add Students + Background Email
    public List<Student> addStudents(List<Student> newStudents) {

        log.info("Adding {} students", newStudents.size());

        List<Student> savedStudents =
                studentRepository.saveAll(newStudents);

        for (Student student : savedStudents) {
            if (student.getEmail() != null &&
                    !student.getEmail().isBlank()) {

                emailService.sendRegistrationEmail(
                        student.getEmail()
                );
            }
        }

        return savedStudents;
    }

    // 3. Get All Students
    public List<Student> getAllStudents() {

        log.info("Fetching all students");

        List<Student> students = studentRepository.findAll();

        return checkRecords(students, "No students found");
    }

    // 4. Update Student
    public Student updateStudent(int id, Student updatedStudent) {

        log.info("Updating student with ID: {}", id);

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with ID: " + id
                        )
                );

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setDep(updatedStudent.getDep());
        existingStudent.setCollege(updatedStudent.getCollege());

        return studentRepository.save(existingStudent);
    }

    // 5. Delete Student By ID
    public String deleteStudent(int id) {

        log.info("Deleting student with ID: {}", id);

        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(
                    "Student not found with ID: " + id
            );
        }

        studentRepository.deleteById(id);

        return "Student Deleted Successfully";
    }

    // 6. Delete All Students
    public String deleteAllStudents() {

        log.info("Deleting all students");

        studentRepository.deleteAll();

        log.info("All students deleted successfully");

        return "All Students Deleted Successfully";
    }

    // DERIVED QUERIES

    // 7. Filter By Department
    public List<Student> getStudentsByDepartment(String dep) {

        log.info("Fetching students from department: {}", dep);

        return checkRecords(
                studentRepository.findByDep(dep),
                "No records found for department: " + dep
        );
    }

    // 8. Filter By Name
    public List<Student> getByName(String name) {

        log.info("Fetching students with name: {}", name);

        return checkRecords(
                studentRepository.findByName(name),
                "No records found for name: " + name
        );
    }

    // 9. Filter By College
    public List<Student> getByCollege(String college) {

        log.info("Fetching students from college: {}", college);

        return checkRecords(
                studentRepository.findByCollege(college),
                "No records found for college: " + college
        );
    }

    // 10. AND
    public List<Student> getByDepAndCollege(String dep, String college) {

        log.info("Fetching students by department: {} and college: {}",
                dep, college);

        return checkRecords(
                studentRepository.findByDepAndCollege(dep, college),
                "No records found for department: " + dep
                        + " and college: " + college
        );
    }

    // 11. OR
    public List<Student> getByDepOrCollege(String dep, String college) {

        log.info("Fetching students by department: {} or college: {}",
                dep, college);

        return checkRecords(
                studentRepository.findByDepOrCollege(dep, college),
                "No records found for the given department or college"
        );
    }

    // 12. NOT
    public List<Student> getByDepNot(String dep) {

        log.info("Fetching students excluding department: {}", dep);

        return checkRecords(
                studentRepository.findByDepNot(dep),
                "No records found excluding department: " + dep
        );
    }

    // 13. String Matching - Containing
    public List<Student> getByNameContaining(String name) {

        log.info("Searching name containing: {}", name);

        return checkRecords(
                studentRepository.findByNameContaining(name),
                "No records found containing name: " + name
        );
    }

    // 14. Starting With
    public List<Student> getByNameStartingWith(String name) {

        log.info("Searching name starting with: {}", name);

        return checkRecords(
                studentRepository.findByNameStartingWith(name),
                "No records found starting with: " + name
        );
    }

    // 15. Ending With
    public List<Student> getByNameEndingWith(String name) {

        log.info("Searching name ending with: {}", name);

        return checkRecords(
                studentRepository.findByNameEndingWith(name),
                "No records found ending with: " + name
        );
    }

    // 16. Ignore Case
    public List<Student> getByNameIgnoreCase(String name) {

        log.info("Searching name ignoring case: {}", name);

        return checkRecords(
                studentRepository.findByNameIgnoreCase(name),
                "No records found for name: " + name
        );
    }

    // 17. College Is Null
    public List<Student> getByCollegeIsNull() {

        log.info("Fetching students with null college");

        return checkRecords(
                studentRepository.findByCollegeIsNull(),
                "No students found with null college"
        );
    }

    // 18. College Is Not Null
    public List<Student> getByCollegeIsNotNull() {

        log.info("Fetching students with non-null college");

        return checkRecords(
                studentRepository.findByCollegeIsNotNull(),
                "No students found with non-null college"
        );
    }

    // 19. Sorting - Ascending
    public List<Student> getByDepOrderByNameAsc(String dep) {

        log.info("Fetching students in {} department in ascending order", dep);

        return checkRecords(
                studentRepository.findByDepOrderByNameAsc(dep),
                "No records found for department: " + dep
        );
    }

    // 20. Sorting - Descending
    public List<Student> getByDepOrderByNameDesc(String dep) {

        log.info("Fetching students in {} department in descending order", dep);

        return checkRecords(
                studentRepository.findByDepOrderByNameDesc(dep),
                "No records found for department: " + dep
        );
    }

    // 21. Top 3
    public List<Student> getTop3ByDep(String dep) {

        log.info("Fetching top 3 students from department: {}", dep);

        return checkRecords(
                studentRepository.findTop3ByDep(dep),
                "No records found for department: " + dep
        );
    }

    // 22. Count
    public long countByDep(String dep) {

        log.info("Counting students in department: {}", dep);

        return studentRepository.countByDep(dep);
    }

    // 23. Exists
    public boolean existsByDep(String dep) {

        log.info("Checking students in department: {}", dep);

        return studentRepository.existsByDep(dep);
    }

    // 24. Delete By Department
    @Transactional
    public String deleteByDep(String dep) {

        log.info("Deleting students from department: {}", dep);

        long deletedCount = studentRepository.deleteByDep(dep);

        if (deletedCount == 0) {
            throw new StudentNotFoundException(
                    "No records found for department: " + dep
            );
        }

        log.info("{} students deleted from department: {}",
                deletedCount, dep);

        return deletedCount + " students deleted from " + dep + " department";
    }
}
