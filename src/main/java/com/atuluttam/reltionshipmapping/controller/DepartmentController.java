package com.atuluttam.reltionshipmapping.controller;


import com.atuluttam.reltionshipmapping.entity.Department;
import com.atuluttam.reltionshipmapping.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.atuluttam.reltionshipmapping.entity.Student;

import java.util.List;

public class DepartmentController
{

    @Autowired
    private DepartmentService deptService;

    @PostMapping
    public Department create(@RequestBody Department department) {
        return deptService.createDepartment(department);
    }

    @GetMapping("/{id}")
    public Department get(@PathVariable int id) {
        return deptService.getDepartmentById(id);
    }

    @GetMapping
    public List<Department> getAll() {
        return deptService.getAllDepartment();
    }

    @PutMapping("/{id}")
    public Department update(@PathVariable int id, @RequestBody Department department) {
        department.setDid(id);
        return deptService.updateDepartment(department);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        deptService.deleteDepartmentById(id);
    }

    @GetMapping("/{id}/students")
    public List<Student> getStudents(@PathVariable int id) {
        return deptService.getStudentsByDepartment(id);
    }
}
