package com.shop.ordersManagement.Orders;

import java.util.List;

import lombok.Data;

@Data
public class OrderRequest {
    private Integer customerId;
    private List<OrderItem> orderItems;
}
