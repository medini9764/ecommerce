package com.ecommerce.microservice.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name ="events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = true)
    private String title;

    @Column(columnDefinition = "Text", nullable = true)
    private  String description;

    @Column(name= "default_capacity",nullable = true)
    private Integer defaultCapacity;

    @Column(name = "default_price", nullable = true)
    private Double defaultPrice;

    @Column(length = 5,nullable = true)
    private String currency;

    @Column(nullable = true)
    private Boolean active = true;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    //--- JPA lifecycle hooks ---

    @PrePersist
    public void onCreate(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void setUpdatedAt(){
        this.updatedAt = LocalDateTime.now();
    }

    //Getter & Setters

    public Long getId(){
        return id;
    }

    public  void setId(Long id){
        this.id = id;
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        this.title =  title;
    }

    public String getDescription(){
        return  description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public Integer getDefaultCapacity(){
        return defaultCapacity;
    }

    public  void  setDefaultCapacity(Integer defaultCapacity){
        this.defaultCapacity = defaultCapacity;
    }

    public Double getDefaultPrice(){
        return  defaultPrice;
    }

    public void setDefaultPrice(Double defaultPrice){
        this.defaultPrice = defaultPrice;
    }

    public String getCurrency(){
        return  currency;
    }

    public void setCurrency(String currency){
        this.currency = currency;
    }

    public Boolean getActive(){
        return active;
    }

    public void setActive(Boolean active){
        this.active =  active;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt(){
        return  updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt){
        this.updatedAt = updatedAt;
    }

}
