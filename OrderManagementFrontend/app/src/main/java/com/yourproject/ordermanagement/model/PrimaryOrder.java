// File: com/yourproject/ordermanagement/model/PrimaryOrder.java
package com.yourproject.ordermanagement.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class PrimaryOrder {
    private Long id;
    private String orderDate;
    private int totalItemQuantity;
    private double totalOrderAmount;
    private String orderType;
    private PaymentMethod paymentMethod;
    private List<PrimaryOrderDetails> orderDetails;

    // Getters and Setters
    public Long getId() { return id; }
    public String getOrderDate() { return orderDate; }
    public int getTotalItemQuantity() { return totalItemQuantity; }
    public double getTotalOrderAmount() { return totalOrderAmount; }
    public String getOrderType() { return orderType; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public List<PrimaryOrderDetails> getOrderDetails() { return orderDetails; }
    public void setId(Long id) { this.id = id; }
    public void setOrderDate(String orderDate) { this.orderDate = orderDate; }
    public void setTotalItemQuantity(int totalItemQuantity) { this.totalItemQuantity = totalItemQuantity; }
    public void setTotalOrderAmount(double totalOrderAmount) { this.totalOrderAmount = totalOrderAmount; }
    public void setOrderType(String orderType) { this.orderType = orderType; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setOrderDetails(List<PrimaryOrderDetails> orderDetails) { this.orderDetails = orderDetails; }
}