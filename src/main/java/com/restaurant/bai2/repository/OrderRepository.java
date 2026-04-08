package com.restaurant.bai2.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {

    public String getAllOrders() {
        return "Danh sách đơn hàng (Dữ liệu từ Bài 2)";
    }

    public String getOrderById(Long id) {
        return "Thông tin đơn hàng ID " + id + " (Dữ liệu từ Bài 2)";
    }
}