package com.shop.ordersManagement.Orders;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.shop.ordersManagement.Customers.Customer;
import com.shop.ordersManagement.Customers.CustomerRepository;
import com.shop.ordersManagement.Exception.ResourceNotFoundException;
import com.shop.ordersManagement.Products.Product;
import com.shop.ordersManagement.Products.ProductRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/*
 * OrderImpl provides implementation for 
 * placing new orders and validating stock based on quantity
 * updating existing products and their stock based on orders placed
 * getting orders based on customerId 
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepo orderRepo;
    private final CustomerRepository customerRepo;
    private final ProductRepo productRepo;
    
     
    @Override
    @Transactional
    public OrderResponse placeOrder(Integer customerId, List<OrderItem> orderItems) {
        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + customerId));
        log.info("Placing order for customerId: {}", customerId);

        double totalAmount = 0.0;

        for (OrderItem item : orderItems) {
            Product product = productRepo.findById(item.getProduct().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + item.getProduct().getId()));

            if (product.getStock() < item.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }

            // Deduct stock
            product.setStock(product.getStock() - item.getQuantity());
            productRepo.save(product);

            // Calculate total
            double itemTotal = product.getPrice() * item.getQuantity();
            item.setPrice(product.getPrice());
            item.setProduct(product);
            totalAmount += itemTotal;
        }

        // Create order
        Order order = Order.builder()
                .customer(customer)
                .items(orderItems)
                .totalAmount(totalAmount)
                .build();

        orderItems.forEach(item -> item.setOrder(order));

        Order savedOrder = orderRepo.save(order);
        log.info("Order saved successfully for customer: {} with total: {}", customer.getName(), totalAmount);

        return mapToOrderResponse(savedOrder);
    }

    @Override
    public List<OrderResponse> getOrdersByCustomer(Integer customerId) {
        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + customerId));
        log.info("Fetching orders for customer: {}", customer.getName());

        List<Order> orders = orderRepo.findByCustomerId(customerId);

        if (orders.isEmpty()) {
            throw new ResourceNotFoundException("No orders found for customer ID: " + customerId);
        }

        return orders.stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    private OrderResponse mapToOrderResponse(Order order) {
        List<OrderItemResponse> itemResponses = order.getItems().stream()
                .map(item -> new OrderItemResponse(
                        item.getId(),
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getPrice()
                ))
                .collect(Collectors.toList());

        return new OrderResponse(
                order.getId(),
                order.getCustomer().getName(),
                itemResponses,
                order.getTotalAmount()
        );
    }
}