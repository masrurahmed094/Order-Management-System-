package com.yourproject.ordermanagement.controller;

import com.yourproject.ordermanagement.dto.OrderRequestDTO;
import com.yourproject.ordermanagement.model.PrimaryOrder;
import com.yourproject.ordermanagement.service.OrderService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<PrimaryOrder> createOrder(@RequestBody OrderRequestDTO orderRequestDTO) {
        PrimaryOrder newOrder = new PrimaryOrder();
        newOrder.setOrderType(orderRequestDTO.getOrderType());
        newOrder.setOrderDetails(orderRequestDTO.getOrderDetails());
        PrimaryOrder createdOrder = orderService.createOrder(newOrder, orderRequestDTO.getPaymentMethodName());
        return new ResponseEntity<>(createdOrder, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PrimaryOrder>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrimaryOrder> getOrderById(@PathVariable Long id) {
        Optional<PrimaryOrder> order = orderService.getOrderById(id);
        return order.map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PrimaryOrder> updateOrder(@PathVariable Long id, @RequestBody OrderRequestDTO orderRequestDTO) {
        try {
            // The fix: pass the DTO directly to the service
            PrimaryOrder updatedOrder = orderService.updateOrder(id, orderRequestDTO);
            return ResponseEntity.ok(updatedOrder);
        } catch (EntityNotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        try {
            orderService.deleteOrder(id);
            return ResponseEntity.noContent().build();
        } catch (EntityNotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}