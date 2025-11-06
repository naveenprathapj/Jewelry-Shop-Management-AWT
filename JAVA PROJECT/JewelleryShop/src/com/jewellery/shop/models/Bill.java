package com.jewellery.shop.models;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Bill implements Serializable {
    private static final long serialVersionUID = 1L;

    private String productName;
    private int quantity;
    private double unitPrice;
    private double totalAmount;
    private LocalDateTime createdAt;

    public Bill() { this.createdAt = LocalDateTime.now(); }

    public Bill(String productName, int quantity, double unitPrice) {
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalAmount = unitPrice * quantity;
        this.createdAt = LocalDateTime.now();
    }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
