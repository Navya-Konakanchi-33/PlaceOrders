package com.shop.ordersManagement.Orders;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.shop.ordersManagement.Products.Product;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a single item within an order.
 *
 * Each {OrderItem} refers to a specific {@link com.shop.ordersManagement.Products.Product},
 * along with the quantity purchased and the price at the time of purchase.
 *
 * Why separate entity?
 * The separation between Order and OrderItem provides:
 * 
 *  ->A Product can appear in many orders, and each Order can contain many products.
 *     That’s a Many-to-Many relationship.
 *  ->Many-to-Many can only be implemented via a mapping (junction) table.
 *  ->order_item — it maps between orders and products
 *  ->Better query performance when fetching item-level details
 *  ->Auditing and tracking of product-level order history
 */

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Each item belongs to one order
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    @JsonBackReference
    private Order order;

    // Mapping to product many orderedItems can have same product
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    @JsonBackReference(value = "product-orderItem")
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private double price; 
}

