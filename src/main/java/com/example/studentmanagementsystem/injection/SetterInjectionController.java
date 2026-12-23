package com.example.studentmanagementsystem.injection;
import com.example.studentmanagementsystem.service.MyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class SetterInjectionController {
    private MyService myService;
    @Autowired
    public void setMyService(MyService myService) {
        this.myService = myService;
    }
    @GetMapping("/setter")
    public String showStudentDetails() {
        myService.SetterInjection();
        return "Setter Injection Working!"+myService.getStudentDetails();
    }
}