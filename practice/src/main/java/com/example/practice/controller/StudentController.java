package com.example.practice.controller;

import com.example.practice.model.Student;
import com.example.practice.service.JwtService;
import com.example.practice.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    @Autowired
    JwtService jwtService;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    StudentService service;
    @PostMapping("/create")
   public ResponseEntity<Object> CreateStudent(@RequestBody Student student){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createStudent(student));
    }
    @GetMapping("/fetch")
    public String fetchstudent(){
        return "Fetched a student";
    }
    @PostMapping("/studentlogin") //play with url
    public String Login(@RequestBody Student student ){// try with different Student table or a DTO class
        Authentication a =new UsernamePasswordAuthenticationToken(student.getName(),student.getPassword());
        Authentication authentication = authenticationManager.authenticate(a);
        if(authentication.isAuthenticated()){ // i forgot here
            return jwtService.generateToken(authentication.getName());
        }
        return "in valid";

    }


}
