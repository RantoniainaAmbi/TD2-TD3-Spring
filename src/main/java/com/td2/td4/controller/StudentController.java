package com.td2.td4.controller;

import com.td2.td4.exception.BadRequestException;
import com.td2.td4.model.Student;
import com.td2.td4.service.StudentService;
import com.td2.td4.validator.StudentValidator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController() {
        this.studentService = new StudentService(new StudentValidator());
    }

    @PostMapping("/students")
    public ResponseEntity<?> createStudents(@RequestBody List<Student> students) {
        try {
            List<Student> result = studentService.createStudents(students);

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(result);

        } catch (BadRequestException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
}