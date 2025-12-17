package com.atuluttam.reltionshipmapping.repository;

import com.atuluttam.reltionshipmapping.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;



public interface StudentRepository extends JpaRepository<Student, Integer >
{
}
