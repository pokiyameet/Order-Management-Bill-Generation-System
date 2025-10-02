package com.example.Order.controller;

import com.example.Order.model.Order;
import com.example.Order.model.OrderItem;
import com.example.Order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping("/create/{customerId}")
    public Order createOrder(@PathVariable int customerId, @RequestBody List<OrderItem> orderItems) {
        return orderService.createOrder(customerId, orderItems);
    }

    @PostMapping("/pay/{orderId}")
    public Order payOrder(@PathVariable int orderId) {
        return orderService.markOrderAsPaid(orderId);
    }

    @GetMapping("/all")
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }
}
