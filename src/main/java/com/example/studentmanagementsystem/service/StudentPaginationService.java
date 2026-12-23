package com.example.studentmanagementsystem.service;
import com.example.studentmanagementsystem.entity.Student;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import com.example.studentmanagementsystem.repository.StudentRepository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class StudentPaginationService {
    private final StudentRepository studentRepository;
    public StudentPaginationService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }
    //Page<Student>-->return student data+pagination detail
    public Page<Student> getStudentsWithPagination(int page,int size){
        Pageable pageable= PageRequest.of(page,size);
        return studentRepository.findAll(pageable);

    }
    public Page<Student> getStudentSortBydepAndName(int page,int size){
        Sort sort=Sort.by("dep").descending()
                .and(Sort.by("name").ascending());
        Pageable pageable= PageRequest.of(page,size,sort);
        return studentRepository.findAll(pageable);

    }

    public Page<Student> getStudentsSorted(int page, int size, String field, String direction){
        Sort sort=direction.equalsIgnoreCase("desc")?Sort.by(field).descending():Sort.by(field).ascending();//?: Ternary Operator
        Pageable pageable=PageRequest.of(page,size,sort);
        return studentRepository.findAll(pageable);
    }
    public Page<Student> getAllStudentsSortedBeforePagination(int page,int size,String field, String direction){
        Sort sort=direction.equalsIgnoreCase("desc")?
                Sort.by(field).descending():Sort.by(field).ascending();

        Pageable pageable=PageRequest.of(page, size, sort);
        return studentRepository.findAll(pageable);
    }


    public Page<Student> getStudentsSortedWithinpage(int page,int size,String direction){
        //Fetch
        Pageable pageable=PageRequest.of(page, size);
        Page<Student> studentPage=studentRepository.findAll(pageable);
        //sort
        //postman response get the content array
        List<Student> students = new ArrayList<>(studentPage.getContent());

        //def rule
        Comparator<Student> comparator=direction.equalsIgnoreCase("desc")?
                Comparator.comparing(Student::getName,String.CASE_INSENSITIVE_ORDER).reversed()
                :Comparator.comparing(Student::getName,String.CASE_INSENSITIVE_ORDER);
        students.sort(comparator);
        //Return the sorted list as page
       // PageImpl is a class that creates a Page object using the content, pagination information, and total record count.
        return new PageImpl<>(students,pageable,studentPage.getTotalElements());


    }
}
