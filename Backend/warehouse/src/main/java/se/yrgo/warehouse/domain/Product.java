package se.yrgo.warehouse.domain;

import jakarta.persistence.*;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @ManyToOne
    @JoinColumn
    private Category category;
    @ManyToOne
    @JoinColumn
    private SubCategory subcategory;
    private double price;
    @ManyToOne
    @JoinColumn
    private Shelf shelf;
    private int inStock;
    @Column(length = 600)
    private String description;

    public Product(){}

    public Long getId() {return id;}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public Category getCategory() {return category;}

    public void setCategory(Category category) {this.category = category;}

    public SubCategory getSubcategory() {return subcategory;}

    public void setSubcategory(SubCategory subcategory) {this.subcategory = subcategory;}

    public double getPrice() {return price;}

    public void setPrice(double price) {this.price = price;}

    public Shelf getShelf() {return shelf;}

    public void setShelf(Shelf shelf) {this.shelf = shelf;}

    public int getInStock() {return inStock;}

    public void setInStock(int inStock) {this.inStock = inStock;}

    public String getDescription() { return description;}

    public void setDescription(String description) {this.description = description;}
}
