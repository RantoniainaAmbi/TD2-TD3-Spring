package com.td2.td2spring.controller;

import com.td2.td2spring.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {
    private List<Student> studentsList = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome(@RequestParam(name = "name") String name) {
        return "Welcome " + name;
    }

    @PostMapping("/students")
    public String addStudents(@RequestBody List<Student> newStudents) {
        studentsList.addAll(newStudents);
        return studentsList.stream()
                .map(student -> student.getFirstName() + " " + student.getLastName())
                .collect(Collectors.joining(", "));
    }

    @GetMapping("/students")
    public String getStudents(@RequestHeader(value = "Accept", defaultValue = "text/plain") String acceptHeader) {
        if (acceptHeader.contains("text/plain")) {
            return studentsList.stream()
                    .map(student -> student.getFirstName() + " " + student.getLastName())
                    .collect(Collectors.joining(", "));
        } else {
            return "Format non supporté";
        }
    }
}
