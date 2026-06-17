package com.example.StudentCourse;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private final CourseRepository repo;
    ArrayList<Course> courses = new ArrayList<>();
    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }
    public List<Course> findAll() {
        return courses;
    }
    public Course save(Course course) {
        courses.add(course);
        return course;
    }
}
