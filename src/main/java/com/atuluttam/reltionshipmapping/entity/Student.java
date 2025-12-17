package com.atuluttam.reltionshipmapping.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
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
     private Passport passport;

     @ManyToOne(fetch = FetchType.LAZY)
     @JoinColumn(name = "department_id", referencedColumnName = "did")
      private Department department;

     @ManyToMany
     @JoinTable(name = "Student_Course", joinColumns =
     @JoinColumn(name="sid"), inverseJoinColumns =@JoinColumn(name="cid")
     )
     private List<Course> courseList;


}
