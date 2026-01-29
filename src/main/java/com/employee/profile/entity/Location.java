package com.employee.profile.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Location {
    @Id
    private Integer id;
    private String street;
    private String city;
    private String stateCode;
    private String country;
    private Integer pincode;

}
