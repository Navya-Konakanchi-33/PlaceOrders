package com.shop.ordersManagement.Orders;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data                     // generates getters, setters, toString, equals, hashCode
@AllArgsConstructor       // creates constructor with all fields
@NoArgsConstructor        // default constructor (needed sometimes by frameworks)
public class CustomerOrderReport {

    private Integer customerId;
    private String customerName;
    private Long totalOrders;
}
