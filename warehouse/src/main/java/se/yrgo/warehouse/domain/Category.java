package se.yrgo.warehouse.domain;

import jakarta.persistence.*;

@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String name;

    public Category(){}

    public Long getId() {return id;}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}
}
