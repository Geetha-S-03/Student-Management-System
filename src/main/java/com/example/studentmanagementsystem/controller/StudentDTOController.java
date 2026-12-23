
package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.dto.StudentRequestDTO;
import com.example.studentmanagementsystem.dto.StudentResponseDTO;
import com.example.studentmanagementsystem.service.StudentDTOService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dto/students")
public class StudentDTOController {

    private final StudentDTOService studentDTOService;

    public StudentDTOController(StudentDTOService studentDTOService) {
        this.studentDTOService = studentDTOService;
    }

    // POST: http://localhost:8080/dto/students
    // Body: StudentRequestDTO JSON
    @PostMapping
    public StudentResponseDTO addStudent(
            @Valid @RequestBody StudentRequestDTO requestDTO) {

        return studentDTOService.addStudent(requestDTO);
    }

    // GET: http://localhost:8080/dto/students
    @GetMapping
    public List<StudentResponseDTO> getAllStudents() {
        return studentDTOService.getALlStudentsDTO();
    }

    // GET: http://localhost:8080/dto/students/1
    @GetMapping("/{id}")
    public StudentResponseDTO getStudentById(@PathVariable int id) {
        return studentDTOService.getStudentByIdDTO(id);
    }

    // PUT: http://localhost:8080/dto/students/1
    // Body: StudentRequestDTO JSON
    @PutMapping("/{id}")
    public StudentResponseDTO updateStudent(
            @PathVariable int id,
            @RequestBody StudentRequestDTO requestDTO) {

        return studentDTOService.updateStudentDTO(id, requestDTO);
    }

    // DELETE: http://localhost:8080/dto/students/1
    @DeleteMapping("/{id}")
    public String deleteStudentById(@PathVariable int id) {
        return studentDTOService.deleteStudentByIdDTO(id);
    }

    // DELETE: http://localhost:8080/dto/students
    @DeleteMapping
    public String deleteAllStudents() {
        return studentDTOService.deleteAllStudentsDTO();
    }
//Pagination + sorting DTO
    // GET: http://localhost:8080/dto/students/paginated?page=0&size=5
    // Sorting ASC: ?page=0&size=5&sort=name,asc
    // Sorting DESC: ?page=0&size=5&sort=name,desc
    // Multiple Sorting: ?page=0&size=5&sort=dep,asc&sort=name,desc
    @GetMapping("/paginated")
    public Page<StudentResponseDTO> getAllStudentsDTOPaginated(
            Pageable pageable) {

        return studentDTOService.getAllStudentsDTOPaginated(pageable);
    }
}
