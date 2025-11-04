package com.shop.ordersManagement.Orders;

import java.util.List;


public interface OrderService {
	 Order placeOrder(Integer customerId, List<OrderItem> orderItems);
	 List<Order> getOrdersByCustomer(Integer customerId);

}
