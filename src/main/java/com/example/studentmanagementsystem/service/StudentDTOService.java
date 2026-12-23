package com.example.studentmanagementsystem.service;

import com.example.studentmanagementsystem.dto.StudentRequestDTO;
import com.example.studentmanagementsystem.dto.StudentResponseDTO;
import com.example.studentmanagementsystem.exception.StudentNotFoundException;
import com.example.studentmanagementsystem.entity.Student;
import com.example.studentmanagementsystem.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentDTOService {
    private final StudentRepository studentRepository;
    public StudentDTOService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }
    //DTO-> Entity(Request)
    //return type StudentResponseDTO becoz it convert the DTO->Entity then it returns that entity to the repository layer
    //Argument is from the postman that belongs to the StudentRequestDTO
    public StudentResponseDTO addStudent(StudentRequestDTO requestDTO){
        Student student=new Student();

        //call the getName() method in the StudentRequestDTO class
        //And set that value to the Studnet class name by calling the SetName() present in the Studnet class
         student.setName(requestDTO.getName());
         student.setDep(requestDTO.getDep());
         student.setCollege((requestDTO.getCollege()));
         //save the student details pass the req to Student repo
        Student saveStudent=studentRepository.save(student);
        /*saveStudent{
                "id": 29,
                "name": "Joe",
                "dep": "EEE",
                "college": "KSRCE"
            }*/
        //response sent to the client in the postman in the form of DTO convert the saved Entity->DTO
        return convertToResponseDTO(saveStudent);
        }

        //Entity->DTO(Response)
    public StudentResponseDTO convertToResponseDTO(Student student){
        StudentResponseDTO responseDTO=new StudentResponseDTO();
        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setDep(student.getDep());
        responseDTO.setCollege(student.getCollege());

        return responseDTO;

    }
    //GET All Students using DTO
    public List<StudentResponseDTO> getALlStudentsDTO(){
        //fetch all students from db and store it as list
        List<Student> students=studentRepository.findAll();
        //List elemnts one by one process Stream
        return students.stream()
                //It receives One Student Entity and Return one StudentResponseDTO
                .map(this::convertToResponseDTO)
                //After all conversion change this to List
                .toList();

    }
    // GET Student by ID using DTO
    public StudentResponseDTO getStudentByIdDTO(int id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with ID: " + id));

        return convertToResponseDTO(student);
    }
    // UPDATE Student using DTO
    public StudentResponseDTO updateStudentDTO(int id, StudentRequestDTO requestDTO) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student not found with ID: " + id));

        student.setName(requestDTO.getName());
        student.setDep(requestDTO.getDep());
        student.setCollege(requestDTO.getCollege());

        Student updatedStudent = studentRepository.save(student);

        return convertToResponseDTO(updatedStudent);
    }
    // DELETE Student by ID using DTO
    public String deleteStudentByIdDTO(int id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student not found with ID: " + id));


        studentRepository.delete(student);

        return "Student deleted successfully with ID: " + id;
    }
    // DELETE All Students using DTO
    public String deleteAllStudentsDTO() {

        studentRepository.deleteAll();

        return "All students deleted successfully";
    }
//Pagination Entity->DTO
public Page<StudentResponseDTO> getAllStudentsDTOPaginated(Pageable pageable)
    {
        Page<Student> students = studentRepository.findAll(pageable);
        return students.map(this::convertToResponseDTO);
    }
}
