package se.yrgo.domain;

import jakarta.persistence.*;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String adress;

    @Column(unique = true)
    private String email;

    public Customer(String name, String adress, String email) {
        this.name = name;
        this.adress = adress;
        this.email = email;
    }

    public Customer() {}

    public Long getId() {return id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getAdress() {return adress;}
    public void setAdress(String adress) {this.adress = adress;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

}