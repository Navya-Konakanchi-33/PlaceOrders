package com.shop.ordersManagement.Orders;

public record OrderItemResponse(
        Integer id,
        String productName,
        Integer quantity,
        double price
) {}
