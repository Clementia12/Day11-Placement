package com.example.StudentCourse;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) {
        this.service = service;
    }
    @GetMapping
    public List<Student> getStudents() {
        return service.findAll();
    }
    @PostMapping
    public Student saveStudent(@RequestBody Student student) {
        service.save(student);
        return student;
    }
}
