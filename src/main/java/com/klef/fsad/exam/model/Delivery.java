package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Delivery {

    @Id
    private Integer deliveryId;

    private String name;
    private LocalDate date;
    private String status;

    // Constructors
    public Delivery() {}

    public Delivery(Integer deliveryId, String name, LocalDate date, String status) {
        this.deliveryId = deliveryId;
        this.name = name;
        this.date = date;
        this.status = status;
    }

    public Integer getDeliveryId() { return deliveryId; }
    public void setDeliveryId(Integer deliveryId) { this.deliveryId = deliveryId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}