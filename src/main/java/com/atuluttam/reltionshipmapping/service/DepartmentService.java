package com.atuluttam.reltionshipmapping.service;

import com.atuluttam.reltionshipmapping.entity.Department;
import com.atuluttam.reltionshipmapping.entity.Passport;
import com.atuluttam.reltionshipmapping.entity.Student;
import com.atuluttam.reltionshipmapping.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService
{
    @Autowired
   private DepartmentRepository dr;

    public Department createDepartment(Department department)
    {
        return  dr.save(department);
    }

    public Department updateDepartment(Department department)
    {
        if(!dr.existsById(department.getDid()))
            throw new RuntimeException("Department Not found!!!");
        else
            return dr.save(department);
    }

    public Department getDepartmentById(int did)
    {
        return  dr.findById(did)
                .orElseThrow(()->new RuntimeException("department Not found") );
    }

    public List<Department> getAllDepartment()
    {
        return  dr.findAll();
    }

    public void deleteDepartmentById(int did)
    {
        dr.deleteById(did);
    }

    public List<Student> getStudentsByDepartment(int did)
    {
        return getDepartmentById(did).getStudent();
    }

}
