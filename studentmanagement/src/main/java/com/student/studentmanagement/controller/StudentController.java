package com.student.studentmanagement.controller;


import com.student.studentmanagement.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.student.studentmanagement.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {


        @Autowired
        private StudentService service;

        @GetMapping
        public List<Student> getStudents() {
            return service.getAllStudents();
        }

        @PostMapping
        public Student addStudent(@RequestBody Student student) {
            return service.saveStudent(student);
        }

        @DeleteMapping("/{id}")
        public void deleteStudent(@PathVariable Long id) {
            service.deleteStudent(id);
        }
    }

