package com.rest.restApi.service;

import com.rest.restApi.model.Student;
import com.rest.restApi.repository.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo) {
        this.studentRepo=studentRepo;
    }

    public List<Student> getAllUsers() {
        return studentRepo.findAll();
    }

    public Student saveUser(Student student) {
        return studentRepo.save(student);
    }

    public Student getStudentById(Long id) {
        return studentRepo.findById(id).orElse(null);
    }
}
