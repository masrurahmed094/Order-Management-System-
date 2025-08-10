package com.yourproject.ordermanagement.service;

import com.yourproject.ordermanagement.dto.OrderRequestDTO;
import com.yourproject.ordermanagement.model.PaymentMethod;
import com.yourproject.ordermanagement.model.PrimaryOrder;
import com.yourproject.ordermanagement.model.PrimaryOrderDetails;
import com.yourproject.ordermanagement.repository.PaymentMethodRepository;
import com.yourproject.ordermanagement.repository.PrimaryOrderRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class OrderService {

    @Autowired
    private PrimaryOrderRepository orderRepository;

    @Autowired
    private PaymentMethodRepository paymentMethodRepository;

    public PrimaryOrder createOrder(PrimaryOrder order, String paymentMethodName) {
        // Find the payment method by name
        PaymentMethod paymentMethod = paymentMethodRepository.findByName(paymentMethodName)
                .orElseThrow(() -> new EntityNotFoundException("Payment Method not found with name: " + paymentMethodName));

        order.setPaymentMethod(paymentMethod);
        order.setOrderDate(LocalDate.now());

        int totalQuantity = 0;
        double totalAmount = 0.0;
        for (PrimaryOrderDetails detail : order.getOrderDetails()) {
            totalQuantity += detail.getItemQuantity();
            // FIX: Calculate total amount correctly (quantity * amount)
            totalAmount += detail.getItemQuantity() * detail.getAmount();
            detail.setPrimaryOrder(order);
        }
        order.setTotalItemQuantity(totalQuantity);
        order.setTotalOrderAmount(totalAmount);

        return orderRepository.save(order);
    }
    
    public PrimaryOrder updateOrder(Long id, OrderRequestDTO orderRequestDTO) {
        PrimaryOrder existingOrder = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with ID: " + id));

        // Find the new payment method by name
        PaymentMethod paymentMethod = paymentMethodRepository.findByName(orderRequestDTO.getPaymentMethodName())
                .orElseThrow(() -> new EntityNotFoundException("Payment Method not found with name: " + orderRequestDTO.getPaymentMethodName()));

        // Update order details
        existingOrder.setOrderType(orderRequestDTO.getOrderType());
        existingOrder.setOrderDate(LocalDate.now());
        existingOrder.setPaymentMethod(paymentMethod);

        // Clear existing details and add new ones
        existingOrder.getOrderDetails().clear();
        int totalQuantity = 0;
        double totalAmount = 0.0;
        Set<PrimaryOrderDetails> newDetails = orderRequestDTO.getOrderDetails();
        for (PrimaryOrderDetails detail : newDetails) {
            detail.setPrimaryOrder(existingOrder);
            existingOrder.getOrderDetails().add(detail);
            totalQuantity += detail.getItemQuantity();
            // FIX: Calculate total amount correctly (quantity * amount)
            totalAmount += detail.getItemQuantity() * detail.getAmount();
        }
        existingOrder.setTotalItemQuantity(totalQuantity);
        existingOrder.setTotalOrderAmount(totalAmount);

        return orderRepository.save(existingOrder);
    }

    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new EntityNotFoundException("Order not found with ID: " + id);
        }
        orderRepository.deleteById(id);
    }

    public Optional<PrimaryOrder> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public List<PrimaryOrder> getAllOrders() {
        return orderRepository.findAll();
    }
}