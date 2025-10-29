package com.ecommerce.microservice.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.math.BigDecimal;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @Column()
    private LocalDate date;

    @Column(name = "start_time")
    private LocalTime startTime;

    @Column()
    private Integer quantity;

    @Column(name = "price_per_item", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePerItem;

    @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @Column(name= "status")
    private Integer status;

    @Column(name = "customer_name", nullable = false, length = 100)
    private String customerName;

    @Column(name = "customer_email", length = 100)
    private String customerEmail;

    @Column(name = "customer_phone", length = 20)
    private String customerPhone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id")
    private Invoice invoice;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt =  LocalDateTime.now();

    //Getter & Setters
    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public Event getEvent(){
        return event;
    }

    public  void setEvent(Event event){
        this.event = event;
    }

    public LocalDate getDate(){
        return date;
    }

    public void setDate(LocalDate date){
        this.date = date;
    }

    public LocalTime getStartTime(){
        return  startTime;
    }

    public void setStartTime(LocalTime startTime){
        this.startTime =  startTime;
    }

    public Integer quantity(){
        return quantity;
    }

    public void setQuantity(Integer quantity){
        this.quantity =quantity;
    }

    public BigDecimal getPricePerItem(){
        return pricePerItem;
    }

    public void setPricePerItem(BigDecimal pricePerItem){
        this.pricePerItem = pricePerItem;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public Integer getStatus(){
        return  status;
    }

    public void setStatus(Integer status){
        this.status = status;
    }

    public String getCustomerName(){
        return customerName;
    }

    public void setCustomerName(String customerName){
        this.customerName = customerName;
    }

    public String getCustomerEmail(){
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail){
        this.customerEmail = customerEmail;
    }

    public String getCustomerPhone(){
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone){
        this.customerPhone =  customerPhone;
    }

    public Invoice getInvoice(){
        return invoice;
    }

    public void  setInvoice(Invoice invoice){
        this.invoice = invoice;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt(){
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt){
        this.updatedAt =updatedAt;
    }
}
