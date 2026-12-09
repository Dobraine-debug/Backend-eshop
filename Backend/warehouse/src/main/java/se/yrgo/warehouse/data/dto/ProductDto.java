package se.yrgo.warehouse.data.dto;

import jakarta.persistence.*;
import se.yrgo.warehouse.domain.Category;
import se.yrgo.warehouse.domain.Shelf;
import se.yrgo.warehouse.domain.SubCategory;

public class ProductDto {
    private Long id;
    private String name;
    private String category;
    private String subcategory;
    private double price;
    private String shelf;
    private int inStock;
    private String description;

    public ProductDto(){}

    public Long getId() {return id;}

    public void setId(Long id) {this.id = id;}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public String getCategory() {return category;}

    public void setCategory(String category) {this.category = category;}

    public String getSubcategory() {return subcategory;}

    public void setSubcategory(String subcategory) {this.subcategory = subcategory;}

    public double getPrice() {return price;}

    public void setPrice(double price) {this.price = price;}

    public String getShelf() {return shelf;}

    public void setShelf(String shelf) {this.shelf = shelf;}

    public int getInStock() {return inStock;}

    public void setInStock(int inStock) {this.inStock = inStock;}

    public String getDescription() {return description;}

    public void setDescription(String description) {this.description = description;}
}
