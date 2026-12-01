package com.accounting.pl.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "department")
@Getter
@Setter
public class DepartmentEntity extends BaseEntity {

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "head")
    private Long head;

    @Column(name = "cost_center")
    private String costCenter;

    @Column(name = "revenue_center")
    private String revenueCenter;

    @Column(name = "desired_size")
    private Integer desiredSize;
}
