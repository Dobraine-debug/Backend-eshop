package se.yrgo.warehouse.domain;

import jakarta.persistence.*;

@Entity
public class Shelf {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int capacity;
    private int space;
    private String location;
    private Boolean available;

    public Shelf(){}

    public Long getId() {return id;}

    public int getCapacity() {return capacity;}

    public void setCapacity(int capacity) {this.capacity = capacity;}

    public int getSpace() {return space;}

    public void setSpace(int remainingSpace) {this.space = remainingSpace;}

    public String getLocation() {return location;}

    public void setLocation(String location) {this.location = location;}

    public Boolean getAvailable() {return available;}

    public void setAvailable(Boolean available) {this.available = available;}
}
