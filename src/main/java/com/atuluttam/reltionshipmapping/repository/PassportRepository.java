package com.atuluttam.reltionshipmapping.repository;

import com.atuluttam.reltionshipmapping.entity.Passport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassportRepository extends JpaRepository<Passport, Integer> {
}
