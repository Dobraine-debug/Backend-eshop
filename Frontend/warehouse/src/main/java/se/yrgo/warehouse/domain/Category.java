package se.yrgo.warehouse.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @OneToMany(mappedBy = "category")
    private List<SubCategory> subcategories;


    public Category(){}

    public Long getId() {return id;}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public List<SubCategory> getSubcategories() {return subcategories;}

    public void setSubcategories(List<SubCategory> subcategories) {this.subcategories = subcategories;}
}
