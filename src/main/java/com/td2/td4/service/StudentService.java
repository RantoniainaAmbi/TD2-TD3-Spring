package com.td2.td4.service;

import com.td2.td4.model.Student;
import com.td2.td4.validator.StudentValidator;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private final List<Student> students = new ArrayList<>();
    private final StudentValidator validator;

    public StudentService(StudentValidator validator) {
        this.validator = validator;
    }

    public List<Student> createStudents(List<Student> newStudents) {
        validator.validate(newStudents);
        students.addAll(newStudents);
        return students;
    }
}
