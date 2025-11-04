package com.shop.ordersManagement.Orders;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.shop.ordersManagement.Customers.Customer;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents an order placed by a customer.
 *
 * Each order belongs to a single {@link com.shop.ordersManagement.Customers.Customer}
 * and contains one or more {@link com.shop.ordersManagement.Orders.OrderItem}.
 * It also stores the total amount for all items in the order.
 *
 * Design Note:
 * Keeping {@code Order} separate from {@code OrderItem} allows better flexibility in
 * tracking individual items and calculating totals accurately.
 *
 */


@Entity
@Table(name = "orders") // avoid reserved keyword 'order'
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Mapping to customer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    @JsonBackReference
    private Customer customer;

    // One order has multiple order items
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<OrderItem> items;

    private double totalAmount;

   
}
