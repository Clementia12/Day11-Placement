package com.example.StudentCourse;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;
    ArrayList<Student> students=new ArrayList<>();
    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }
    public List<Student> findAll() {
        return students;
    }
    public Student save(Student student) {
        students.add(student);
        return student;
    }
}
