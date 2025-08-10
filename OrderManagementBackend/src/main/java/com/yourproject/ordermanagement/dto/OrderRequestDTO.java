package com.yourproject.ordermanagement.dto;

import com.yourproject.ordermanagement.model.OrderType;
import com.yourproject.ordermanagement.model.PrimaryOrderDetails;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class OrderRequestDTO {
    private OrderType orderType;
    private String paymentMethodName; // Changed to String
    private Set<PrimaryOrderDetails> orderDetails;
}