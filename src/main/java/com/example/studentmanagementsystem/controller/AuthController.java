
package com.example.studentmanagementsystem.controller;

import com.example.studentmanagementsystem.entity.User;
import com.example.studentmanagementsystem.service.UserService;
import com.example.studentmanagementsystem.util.JwtUtil;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class AuthController {

    private final JwtUtil jwtUtil;
    private final UserService userService;

    // Constructor Injection
    public AuthController(JwtUtil jwtUtil, UserService userService) {
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }

    // Admin account
    @PostMapping("/create-admin")
    public ResponseEntity<User> createAdmin(//@RequestBody User user
                                            @RequestHeader("username") String username,@RequestHeader("password")String password) {
        User user=new User();
        user.setUsername(username);
        user.setPassword(password);
        User createdAdmin = userService.createAdmin(user);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdAdmin);
    }

    // User Registration
    @PostMapping("/register")
    public ResponseEntity<User> register(//@RequestBody User user
                                         @RequestHeader("username") String username,@RequestHeader("password")String password){
    User user=new User();
    user.setUsername(username);
    user.setPassword(password);
        User registeredUser = userService.registerUser(user);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(registeredUser);
    }

    // User Login
    @PostMapping("/login")
    public ResponseEntity<?> login(
           // body--> @RequestBody Map<String, String> request
           @RequestHeader("username") String username,@RequestHeader("password") String password) {

       //body--> String username = request.get("username");
       //body--> String password = request.get("password");

        if (username == null || username.isBlank()
                || password == null || password.isBlank()) {

            return ResponseEntity.badRequest().body(
                    Map.of(
                            "status", 400,
                            "error", "Bad Request",
                            "message", "Username and password are required."
                    )
            );
        }

        User user = userService.loginUser(username, password);

        String token = jwtUtil.generateToken(user.getUsername());

        return ResponseEntity.ok(Map.of("token", token));
    }
}
