package com.atuluttam.reltionshipmapping.entity;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address
{
    private String city;
    private String statename;
    private int pincode;
    @Enumerated(EnumType.STRING)
    private AddressType addtype;
}
