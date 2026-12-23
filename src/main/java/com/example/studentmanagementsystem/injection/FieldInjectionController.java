
package com.example.studentmanagementsystem.injection;

import com.example.studentmanagementsystem.service.MyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FieldInjectionController {
    @Autowired
    private MyService myservice;
    @GetMapping("/field")
    public String testService() {
        myservice.fieldInjection();
        return "Field Injection Working Successfully!";
    }
}
