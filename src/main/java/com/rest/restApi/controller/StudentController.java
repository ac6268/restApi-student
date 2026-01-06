package com.rest.restApi.controller;


import com.rest.restApi.model.Student;
import com.rest.restApi.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
   //this one is Student service to follow mvc structure
   private final StudentService studentService;

   public StudentController(StudentService studentService){
       this.studentService = studentService;
   }

    @GetMapping
    public List<Student> getStudnetsList() {
        return studentService.getAllUsers();
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {


        studentService.saveUser(student);
        return "Student created successfully";
    }


    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id){
         return studentService.getStudentById(id);
    }

}
