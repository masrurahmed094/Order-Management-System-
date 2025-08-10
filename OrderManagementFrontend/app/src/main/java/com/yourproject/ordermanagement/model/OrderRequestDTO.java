// File: com/yourproject/ordermanagement/model/OrderRequestDTO.java
package com.yourproject.ordermanagement.model;

import java.util.Set;

public class OrderRequestDTO {
    private String orderType;
    private String paymentMethodName;
    private Set<PrimaryOrderDetails> orderDetails;

    public OrderRequestDTO(String orderType, String paymentMethodName, Set<PrimaryOrderDetails> orderDetails) {
        this.orderType = orderType;
        this.paymentMethodName = paymentMethodName;
        this.orderDetails = orderDetails;
    }

    public String getOrderType() { return orderType; }
    public void setOrderType(String orderType) { this.orderType = orderType; }
    public String getPaymentMethodName() { return paymentMethodName; }
    public void setPaymentMethodName(String paymentMethodName) { this.paymentMethodName = paymentMethodName; }
    public Set<PrimaryOrderDetails> getOrderDetails() { return orderDetails; }
    public void setOrderDetails(Set<PrimaryOrderDetails> orderDetails) { this.orderDetails = orderDetails; }
}