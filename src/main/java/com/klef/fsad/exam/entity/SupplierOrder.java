package com.klef.fsad.exam.entity;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "supplier_order")
public class SupplierOrder {

    @Id
    @Column(name = "order_id", nullable = false)
    private String supplierOrderId;

    @Column(name = "supplier_name", nullable = false)
    private String name;

    @Column(name = "order_date", nullable = false)
    private LocalDate date;

    @Column(name = "order_status", nullable = false)
    private String status;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "unit_price")
    private Double unitPrice;

    @Column(name = "total_amount")
    private Double totalAmount;

    @Column(name = "description")
    private String description;

    @Column(name = "delivery_date")
    private LocalDate deliveryDate;

    // Constructors
    public SupplierOrder() {
    }

    public SupplierOrder(String supplierOrderId, String name, LocalDate date, String status, 
                         Integer quantity, Double unitPrice, Double totalAmount, String description, LocalDate deliveryDate) {
        this.supplierOrderId = supplierOrderId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalAmount = totalAmount;
        this.description = description;
        this.deliveryDate = deliveryDate;
    }

    // Getters and Setters
    public String getSupplierOrderId() {
        return supplierOrderId;
    }

    public void setSupplierOrderId(String supplierOrderId) {
        this.supplierOrderId = supplierOrderId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    @Override
    public String toString() {
        return "SupplierOrder{" +
                "supplierOrderId='" + supplierOrderId + '\'' +
                ", name='" + name + '\'' +
                ", date=" + date +
                ", status='" + status + '\'' +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                ", totalAmount=" + totalAmount +
                ", description='" + description + '\'' +
                ", deliveryDate=" + deliveryDate +
                '}';
    }
}
