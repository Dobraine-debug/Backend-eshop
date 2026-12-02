package se.yrgo.store.controllers;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

public class Subcategory {
    private String name;

    public Subcategory(){}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

}
