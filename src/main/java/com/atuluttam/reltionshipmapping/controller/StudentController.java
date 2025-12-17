package com.atuluttam.reltionshipmapping.controller;


import com.atuluttam.reltionshipmapping.entity.Course;
import com.atuluttam.reltionshipmapping.entity.Department;
import com.atuluttam.reltionshipmapping.entity.Passport;
import com.atuluttam.reltionshipmapping.entity.Student;
import com.atuluttam.reltionshipmapping.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController
{
    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student student)
    {
           Student s1 = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(s1);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> get(@PathVariable int id)
    {
        Student s =  studentService.getStudent(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(s);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAll()
    {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable int id, @RequestBody Student student)
    {
        student.setId(id);

        return ResponseEntity.status(HttpStatus.OK).body(studentService.updateStudent(student));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable int id)
    {
        studentService.deleteStudent(id);
       return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }


    // Relationships
    @GetMapping("/{id}/passport")
    public Passport getPassport(@PathVariable int id) {
        return studentService.getPassportByStudent(id);
    }

    @GetMapping("/{id}/department")
    public Department getDepartment(@PathVariable int id) {
        return studentService.getDepartmentByStudent(id);
    }

    @GetMapping("/{id}/courses")
    public List<Course> getCourses(@PathVariable int id) {
        return studentService.getCoursesByStudent(id);
    }

    @PostMapping("/{studentId}/passport/{passportId}")
    public Student assignPassport(@PathVariable int studentId, @PathVariable int passportId) {
        return studentService.assignPassportToStudent(studentId, passportId);
    }

    @PostMapping("/{studentId}/department/{deptId}")
    public Student assignDepartment(@PathVariable int studentId, @PathVariable int deptId) {
        return studentService.assignDepartmentToStudent(studentId, deptId);
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public Student addCourse(@PathVariable int studentId, @PathVariable int courseId) {
        return studentService.assignCourseToStudent(studentId, courseId);
    }

    @DeleteMapping("/{studentId}/courses/{courseId}")
    public Student removeCourse(@PathVariable int studentId, @PathVariable int courseId) {
        return studentService.removeCoursefromStudent(studentId, courseId);
    }

}
