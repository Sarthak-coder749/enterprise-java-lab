package com.example.ucs067.studentmanagement.controller;



import com.example.ucs067.studentmanagement.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/exp2")
public class Exp2StudentController {

    @GetMapping("/student")
    public Student getStudent() {
        return new Student(
                1,
                "Rahul",
                "rahul@example.com"
        );
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return List.of(
                new Student(1, "Rahul", "rahul@example.com"),
                new Student(2, "Priya", "priya@example.com"),
                new Student(3, "Amit", "amit@example.com")
        );
    }
}