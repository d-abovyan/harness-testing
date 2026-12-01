package com.accounting.pl.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "contract")
@Getter
@Setter
public class ContractEntity extends BaseEntity {

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "salary")
    private Long salary;

    @Column(name = "weekly_hours")
    private Integer weeklyHours;

    @Column(name = "vacation_per_year")
    private Integer vacationPerYear;

    @Column(name = "department")
    private Long department;

    @Column(name = "position")
    private Long position;
}
