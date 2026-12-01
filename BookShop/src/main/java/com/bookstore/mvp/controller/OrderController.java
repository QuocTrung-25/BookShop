package com.bookstore.mvp.controller;

import com.bookstore.mvp.entity.Order;
import com.bookstore.mvp.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody Map<String, Object> payload) {
        try {
            String name = (String) payload.get("customerName");
            String phone = (String) payload.get("phone");
            String address = (String) payload.get("address");
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> items = (List<Map<String, Object>>) payload.get("items");

            Order order = orderService.placeOrder(name, phone, address, items);
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public List<Order> getOrders() {
        return orderRepositoryOrders();
    }
    
    private List<Order> orderRepositoryOrders() {
        return orderService.getAllOrders();
    }
}
