package com.atuluttam.reltionshipmapping.service;

import com.atuluttam.reltionshipmapping.entity.Course;
import com.atuluttam.reltionshipmapping.entity.Department;
import com.atuluttam.reltionshipmapping.entity.Student;
import com.atuluttam.reltionshipmapping.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService
{
    @Autowired
    private CourseRepository cr;

    public Course createCourse(Course course)
    {
        return  cr.save(course);
    }

    public Course updateCourse(Course course)
    {
        if(!cr.existsById(course.getId()))
            throw new RuntimeException("Course Not found!!!");
        else
            return cr.save(course);
    }

    public Course  getCourseById(int cid)
    {
        return  cr.findById(cid)
                .orElseThrow(()->new RuntimeException("Course Not found") );
    }

    public List<Course> getAllCourse()
    {
        return  cr.findAll();
    }

    public void deleteCourseById(int cid)
    {
        cr.deleteById(cid);
    }

    public List<Student> getStudentsByCourse(int cid)
    {
        return getCourseById(cid).getStudentList();
    }



}
