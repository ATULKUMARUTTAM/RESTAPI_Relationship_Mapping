package com.atuluttam.reltionshipmapping.repository;

import com.atuluttam.reltionshipmapping.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
}
