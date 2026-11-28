package com.example.jdbc.controller;


import com.example.jdbc.model.Student;
import com.example.jdbc.repository.StudentRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    private final StudentRepo studentRepo;

    public StudentController(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @GetMapping
    public String getName(){
        System.out.println("hello world");
        return "hello world";

    }

    @PostMapping("/students")
    public Student createStudent(@RequestBody Student student) {
        return studentRepo.createStudent(student);
    }

    @PutMapping("/students/{id}")
    public Student updateStudent(@RequestBody Student student, @PathVariable Long id){
        return studentRepo.updateStudent(id, student);
    }

    @GetMapping("/allstudents")
    public List<Student> getallStudent(){
        return studentRepo.getallStudent();
    }

}
