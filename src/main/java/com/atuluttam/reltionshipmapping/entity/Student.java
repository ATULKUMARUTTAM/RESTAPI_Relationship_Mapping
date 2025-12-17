package com.atuluttam.reltionshipmapping.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Student
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String sname;

    @Embedded
    private Address address;

     @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
     @JoinColumn(name = "passport_id", referencedColumnName = "pid")
     @JsonIgnore
     private Passport passport;

     @ManyToOne(fetch = FetchType.LAZY)
     @JoinColumn(name = "department_id", referencedColumnName = "did")
     @JsonIgnore
     private Department department;

     @ManyToMany
     @JoinTable(name = "Student_Course", joinColumns =
     @JoinColumn(name="sid"), inverseJoinColumns =@JoinColumn(name="cid")
     )
     @JsonIgnore
     private List<Course> courseList;

    public Student(String sname, Address address, Passport passport, Department department, List<Course> courseList) {
        this.sname = sname;
        this.address = address;
        this.passport = passport;
        this.department = department;
        this.courseList = courseList;
    }
}
