package com.accounting.pl.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "dummy")
@Getter
@Setter
public class Dummy {

    @Id
    private Long id;
}
