package com.student.studentmanagement.service;


import com.student.studentmanagement.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.student.studentmanagement.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {

        @Autowired
        private StudentRepository repo;

        public List<Student> getAllStudents() {
            return repo.findAll();
        }

        public Student saveStudent(Student student) {
            return repo.save(student);
        }

        public void deleteStudent(Long id) {
            repo.deleteById(id);
        }
}
