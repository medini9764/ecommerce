package com.ecommerce.microservice.model;

import jakarta.persistence.*;
@Entity
@Table(name = "invoices")

public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = true)
    private String title;

    @Column(columnDefinition = "Text", nullable = true)
    private  String description;

    @Column(nullable = true)
    private Boolean active = true;

    //Getter & Setters

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(){
        this.title = title;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public Boolean getActive(){
        return active;
    }

    public void setActive(Boolean active){
        this.active =  active;
    }
}

