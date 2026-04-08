package com.restaurant.bai3.controller;

import com.restaurant.bai3.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bai3/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * Triển khai theo Cách A: Sử dụng @PathVariable
     * URL: http://localhost:8080/bai3/orders/5
     */
    @GetMapping("/{id}")
    public String getOrderDetails(@PathVariable("id") Long id) {
        return orderService.getOrderDetails(id);
    }
}