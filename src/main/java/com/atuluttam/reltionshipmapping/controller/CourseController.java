package com.atuluttam.reltionshipmapping.controller;

import com.atuluttam.reltionshipmapping.entity.Course;
import com.atuluttam.reltionshipmapping.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.atuluttam.reltionshipmapping.entity.Student;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @PostMapping
    public Course create(@RequestBody Course course) {
        return courseService.createCourse(course);
    }

    @GetMapping("/{id}")
    public Course get(@PathVariable int id) {
        return courseService.getCourseById(id);
    }

    @GetMapping
    public List<Course> getAll() {
        return courseService.getAllCourse();
    }

    @PutMapping("/{id}")
    public Course update(@PathVariable int id, @RequestBody Course course) {
        course.setId(id);
        return courseService.updateCourse(course);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        courseService.deleteCourseById(id);
    }

    @GetMapping("/{id}/students")
    public List<Student> getStudents(@PathVariable int id) {
        return courseService.getStudentsByCourse(id);
    }
}
