package com.example.studentmanagementsystem.injection;
import com.example.studentmanagementsystem.service.MyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class ConstructorInjectionController {
    private final MyService myService;
    public ConstructorInjectionController(MyService myService) {
        this.myService = myService;
    }
    @GetMapping("/constructor")
    public String showStudentDetails() {
        myService.constructorInjection();
        return "Constructor Injection Working!   "+myService.getStudentDetails();
    }
}
