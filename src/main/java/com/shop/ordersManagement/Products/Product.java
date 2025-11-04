package com.shop.ordersManagement.Products;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.shop.ordersManagement.Orders.OrderItem;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/*
 * Product Entity to get customer details from database &
 * save details of product by mapping to database fields
 */
@Entity
@Table(
    name = "products"
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;

    private String name;
    
    private double price;

    private Integer stock;
    
    //One Product can be ordered multiple times
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = false)
    @ToString.Exclude
    @Builder.Default
    @JsonManagedReference(value = "product-orderItem")
    private List<OrderItem> orderItems = List.of();
}