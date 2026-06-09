// TODO: change this package to match your repo (look at the example entity already provided).
package com.example.financialadvisor.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    // One category can be applied to zero or more securities.
    @OneToMany(mappedBy = "category")
    private List<Security> securities = new ArrayList<>();

    // JPA requires a no-arg constructor.
    protected Category() {
    }

    public Category(String name) {
        this.name = name;
        this.securities = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Security> getSecurities() {
        return securities;
    }

    public void setSecurities(List<Security> securities) {
        this.securities = securities;
    }
}
