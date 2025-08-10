package com.yourproject.ordermanagement.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "primary_order")
@Getter
@Setter
public class PrimaryOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate orderDate;

    private int totalItemQuantity;

    private double totalOrderAmount;

    @Enumerated(EnumType.STRING)
    private OrderType orderType;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "payment_method_id", nullable = false)
    private PaymentMethod paymentMethod;

    @OneToMany(mappedBy = "primaryOrder", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<PrimaryOrderDetails> orderDetails = new HashSet<>();
}