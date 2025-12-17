package com.atuluttam.reltionshipmapping.service;

import com.atuluttam.reltionshipmapping.entity.Course;
import com.atuluttam.reltionshipmapping.entity.Department;
import com.atuluttam.reltionshipmapping.entity.Passport;
import com.atuluttam.reltionshipmapping.entity.Student;
import com.atuluttam.reltionshipmapping.repository.CourseRepository;
import com.atuluttam.reltionshipmapping.repository.DepartmentRepository;
import com.atuluttam.reltionshipmapping.repository.PassportRepository;
import com.atuluttam.reltionshipmapping.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService
{
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private PassportRepository passportRepository;

    @Autowired
    private DepartmentRepository departmentRepository;


    public Student createStudent(Student student)
    {
        return studentRepository.save(student);
    }

    public Student updateStudent(Student student)
    {
        if(!studentRepository.existsById(student.getId()))
            throw new RuntimeException("Student Not Found!!!");
        else
            return studentRepository.save(student);
    }

    public Student getStudent(int id)
    {
        return studentRepository.findById(id).orElseThrow(()->new RuntimeException("Student Not found !!!"));
    }

    public List<Student> getAllStudents()
    {
        return studentRepository.findAll();
    }

    public void deleteStudent(int id)
    {
        if(!studentRepository.existsById(id))
            throw new RuntimeException("Student Not found!!!");
        else
            studentRepository.deleteById(id);
    }

    //////////////////////////////Combined Opertation//////////////////////

    public Passport getPassportByStudent(int sid)
    {
           return getStudent(sid).getPassport();
    }

    public Department getDepartmentByStudent(int sid)
    {
        return getStudent(sid).getDepartment();
    }

    public List<Course> getCoursesByStudent(int sid)
    {
        return getStudent(sid).getCourseList();
    }

    @Transactional
    public Student assignPassportToStudent(int sid, int pid)
    {
          Student student = getStudent(sid);
          Passport passport = passportRepository.findById(pid)
                  .orElseThrow(()->new RuntimeException("Passport Not found!!"));

          student.setPassport(passport);
          return studentRepository.save(student);
    }

    @Transactional
    public Student assignDepartmentToStudent(int sid, int did)
    {
        Student student = getStudent(sid);
        Department department = departmentRepository.findById(did)
                .orElseThrow(()->new RuntimeException("Department Not found"));

        student.setDepartment(department);
        return studentRepository.save(student);
    }

    @Transactional
    public Student assignCourseToStudent(int sid, int cid)
    {
        Student student = getStudent(sid);
        Course course = courseRepository.findById(cid)
                .orElseThrow(()->new RuntimeException("Course not found !!!!"));

        student.getCourseList().add(course);
        course.getStudentList().add(student);
        return studentRepository.save(student);
    }

    @Transactional
    public Student removeCoursefromStudent(int sid, int cid)
    {
        Student student  = getStudent(sid);
        Course course = courseRepository.findById(cid)
                .orElseThrow(()-> new RuntimeException("Course Not found !!"));

        student.getCourseList().remove(course);

        return studentRepository.save(student);
    }
}
