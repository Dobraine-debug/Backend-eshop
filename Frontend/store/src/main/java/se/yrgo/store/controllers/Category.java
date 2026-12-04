package se.yrgo.store.controllers;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

public class Category {
    private String name;
    private List<Subcategory> subcategories;


    public Category(){}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public List<Subcategory> getSubcategories() {return subcategories;}

    public void setSubcategories(List<Subcategory> subcategories) {this.subcategories = subcategories;}
}
