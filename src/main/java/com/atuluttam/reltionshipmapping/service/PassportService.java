package com.atuluttam.reltionshipmapping.service;

import com.atuluttam.reltionshipmapping.entity.Passport;
import com.atuluttam.reltionshipmapping.entity.Student;
import com.atuluttam.reltionshipmapping.repository.PassportRepository;
import com.atuluttam.reltionshipmapping.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PassportService
{
    @Autowired
    private PassportRepository pr;

    @Autowired
    private StudentRepository sr;

    public Passport createPassport(Passport passport)
    {
        return  pr.save(passport);
    }

    public Passport updatePassport(Passport passport)
    {
        if(!pr.existsById(passport.getPid()))
            throw new RuntimeException("Passport Not found!!!");
        else
           return pr.save(passport);
    }

    public Passport getPassportById(int pid)
    {
        return  pr.findById(pid)
                .orElseThrow(()->new RuntimeException("passport Not found") );
    }

    public List<Passport> getAllPassport()
    {
        return  pr.findAll();
    }

    public void deletePassportById(int pid)
    {
        pr.deleteById(pid);
    }

    public Student getStudentByPassport(int pid)
    {
        return getPassportById(pid).getStudent();
    }

}
