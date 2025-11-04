package com.shop.ordersManagement.Orders;

import java.util.List;

import org.springframework.stereotype.Service;

import com.shop.ordersManagement.Customers.Customer;
import com.shop.ordersManagement.Customers.CustomerRepository;
import com.shop.ordersManagement.Exception.ResourceNotFoundException;
import com.shop.ordersManagement.Products.Product;
import com.shop.ordersManagement.Products.ProductRepo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{
	private final OrderRepo orderRepo;
	private final CustomerRepository customerRepo;
	private final ProductRepo productRepo;

	@Override
	public Order placeOrder(Integer customerId, List<OrderItem> orderItems) {
		Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with Id: "+customerId));
		log.info("Placing order for customerId: {}", customerId);

        // Validate stock and calculate total
        double totalAmount = 0.0;
        for (OrderItem item : orderItems) {
            Product product = productRepo.findById(item.getProduct().getId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            if (product.getStock() < item.getQuantity()) {
                throw new RuntimeException("Insufficient stock for " + product.getName());
            }

            // Deduct stock
            product.setStock(product.getStock() - item.getQuantity());
            productRepo.save(product);

            // Calculate total
            double itemTotal = (double)(product.getPrice()*item.getQuantity());
            item.setPrice(product.getPrice());
            item.setProduct(product);
            totalAmount+=itemTotal;
        }
        // Create order
        Order order = Order.builder()
                .customer(customer)
                .items(orderItems)
                .totalAmount(totalAmount)
                .build();
        log.info("order created succesfully with products {}",order.toString() );

        orderItems.forEach(item -> item.setOrder(order));

        return orderRepo.save(order);
    }
	

	@Override
	public List<Order> getOrdersByCustomer(Integer customerId) {
	    
	    Customer customer = customerRepo.findById(customerId)
	            .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + customerId));
	    log.info("Getting order details for customerId: {}", customerId);

	    List<Order> orders = orderRepo.findByCustomerId(customerId);

	    if (orders.isEmpty()) {
	        throw new ResourceNotFoundException("No orders found for customer ID: " + customerId);
	    }

	    return orders;
	}

	
	

}
