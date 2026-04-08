package com.restaurant.bai4.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public String getAllOrders() {
        return "Danh sách đơn hàng bài 4";
    }
}