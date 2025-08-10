package com.yourproject.ordermanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "primary_order_details")
@Getter
@Setter
public class PrimaryOrderDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemCode;

    private int itemQuantity;

    private double amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "primary_order_id", nullable = false)
    @JsonIgnore
    private PrimaryOrder primaryOrder;
}