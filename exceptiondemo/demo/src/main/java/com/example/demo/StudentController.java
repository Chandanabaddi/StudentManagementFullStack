package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public String getStudent(@PathVariable int id) {

        if (id != 1) {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return "Student Found: ID = 1, Name = Chandana";
    }
}
