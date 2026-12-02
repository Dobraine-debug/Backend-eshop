package se.yrgo.warehouse.data.dto;

import java.util.List;

public class CategoryDto {
    private String name;
    private List<SubcategoryDto> subcategories;

    public CategoryDto(){}

    public CategoryDto(String name, List<SubcategoryDto> subcategories){
        this.name = name;
        this.subcategories = subcategories;
    }

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public List<SubcategoryDto> getSubcategories() {return subcategories;}

    public void setSubcategories(List<SubcategoryDto> subcategories) {this.subcategories = subcategories;}
}
