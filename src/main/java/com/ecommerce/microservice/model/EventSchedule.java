package com.ecommerce.microservice.model;

import jakarta.persistence.*;
import  java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "event_schedules")

public class EventSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @Column(name = "day_of_week", nullable = true)
    private Integer dayOfWeek;

    @Column(name = "start_time", nullable = true)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = true)
    private LocalTime endTime;

    @Column(name = "capacity", nullable = true)
    private  Integer capacity;

    @Column(name = "price", nullable = true)
    private  Double price;

    @Column(nullable = false)
    private Boolean active = true;

    public Long getId(){
        return id;
    }

    public  void setId(Long id){
        this.id = id;
    }

    public Event getEvent(){
        return event;
    }

    public void setEvent(Event event){
        this.event = event;
    }

    public  Integer getDayOfWeek(){
        return  dayOfWeek;
    }

    public void setDayOfWeek(Integer dayOfWeek){
        this.dayOfWeek = dayOfWeek;
    }

    public LocalTime getStartTime(){
        return startTime;
    }

    public void setStartTime(LocalTime startTime){
        this.startTime = startTime;
    }

    public LocalTime getEndTime(){
        return endTime;
    }

    public void setEndTime(LocalTime endTime){
        this.endTime = endTime;
    }

    public Integer getCapacity(){
        return capacity;
    }

    public void setCapacity(Integer capacity){
        this.capacity = capacity;
    }

    public Double getPrice(){
        return price;
    }

    public void setPrice(Double price){
        this.price = price;
    }

    public  Boolean getActive(){
        return active;
    }

    public void setActive(Boolean active){
        this.active = active;
    }
}
