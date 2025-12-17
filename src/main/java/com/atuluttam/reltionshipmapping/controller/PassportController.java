package com.atuluttam.reltionshipmapping.controller;

import com.atuluttam.reltionshipmapping.entity.Passport;
import com.atuluttam.reltionshipmapping.entity.Student;
import com.atuluttam.reltionshipmapping.service.PassportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/passports")
public class PassportController
{

    @Autowired
    private PassportService passportService;

    @PostMapping
    public Passport create(@RequestBody Passport passport) {
        return passportService.createPassport(passport);
    }

    @GetMapping("/{id}")
    public Passport get(@PathVariable int id) {
        return passportService.getPassportById(id);
    }

    @GetMapping
    public List<Passport> getAll() {
        return passportService.getAllPassport();
    }

    @PutMapping("/{id}")
    public Passport update(@PathVariable int id, @RequestBody Passport passport) {
        passport.setPid(id);
        return passportService.updatePassport(passport);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        passportService.deletePassportById(id);
    }

    @GetMapping("/{id}/student")
    public Student getStudent(@PathVariable int id) {
        return passportService.getStudentByPassport(id);
    }
}
