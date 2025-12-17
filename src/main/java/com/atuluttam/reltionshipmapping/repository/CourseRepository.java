package com.atuluttam.reltionshipmapping.repository;

import com.atuluttam.reltionshipmapping.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer> {
}
