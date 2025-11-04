package com.shop.ordersManagement.Customers;

public record CustomerResponse(
        Integer id,
        String name,
        String email,
        String phone
) {}
