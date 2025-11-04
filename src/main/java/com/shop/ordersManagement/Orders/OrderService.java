package com.shop.ordersManagement.Orders;

import java.util.List;


public interface OrderService {
	 OrderResponse placeOrder(Integer customerId, List<OrderItem> orderItems);
	 List<OrderResponse> getOrdersByCustomer(Integer customerId);

}
