package com.ecommerce.microservice.model;

import jakarta.persistence.*;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Entity
@Table(name = "blocked_slots")
public class BlockedSlot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="event_id",nullable = false)
    private Event event;

    @Column(nullable = true)
    private LocalDate date;

    @Column(name = "start_time", nullable = true)
    private LocalTime startTime;

    @Column(name = "blocked_qty")
    private Integer blockedQty;

    @Column(name = "is_full_block", nullable = false)
    private Boolean isFullBlock =false;

    @Column(name = "recurring_weekly", nullable = false)
    private Boolean recurringWeekly = false;

    @Column(columnDefinition = "TEXT")
    private String reason;

    @Column(name = "admin_id")
    private Long adminId;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // --- Getters & Setters ---
    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public Event getEvent(){
        return event;
    }

    public void setId(Event event){
        this.event = event;
    }

    public LocalDate getDate(){
        return date;
    }

    public void setDate(LocalDate date){
        this.date = date;
    }

    public LocalTime getStartTime(){
        return startTime;
    }

    public void setStartTime(LocalTime startTime){
        this.startTime = startTime;
    }

    public Integer getBlockedQty(){
        return  blockedQty;
    }

    public void setBlockedQty(Integer blockedQty){
        this.blockedQty = blockedQty;
    }

    public Boolean getIsFullBlock(){
        return  isFullBlock;
    }

    public void setIsFullBlock(Boolean isFullBlock){
        this.isFullBlock = isFullBlock;
    }

    public Boolean getRecurringWeekly(){
        return recurringWeekly;
    }

    public String getReason(){
        return  reason;
    }

    public void setReason(String reason){
        this.reason =reason;
    }

    public Long getAdminId(){
        return adminId;
    }

    public void setAdminId(Long adminId){
        this.adminId = adminId;
    }

    public  LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }

}
