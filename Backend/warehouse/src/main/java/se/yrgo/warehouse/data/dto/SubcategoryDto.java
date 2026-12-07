package se.yrgo.warehouse.data.dto;

public class SubcategoryDto {
    private String name;

    public SubcategoryDto(){}

    public SubcategoryDto(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
