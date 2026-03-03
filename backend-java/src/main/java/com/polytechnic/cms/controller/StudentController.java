package com.polytechnic.cms.controller;

import com.polytechnic.cms.model.Student;
import com.polytechnic.cms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/{regNumber}")
    public ResponseEntity<Student> getStudentByRegNumber(@PathVariable String regNumber) {
        return studentRepository.findByRegNumber(regNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
