package com.shop.ordersManagement.Orders;

import java.util.List;

public record OrderResponse(
        Integer orderId,
        String customerName,
        List<OrderItemResponse> items,
        double totalPrice
) {}
