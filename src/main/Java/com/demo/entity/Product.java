package com.demo.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Product extends PanacheEntity {

    @NotBlank
    public String name;

    @Min(0)
    public double price;
}