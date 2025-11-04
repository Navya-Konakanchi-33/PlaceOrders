package com.shop.ordersManagement.Customers;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.shop.ordersManagement.Orders.Order;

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
 * Customer Entity to get customer details from database &
 * save details of customer by mapping to database fields
 */

@Entity
@Table(name = "customer")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;

    
    private String name;

    
    private String email;

   
    private String phone;
    
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = false)
    @ToString.Exclude//to avoid circular reference
    @Builder.Default// to set default values else gives null instead of empty list
    @JsonManagedReference
    private List<Order> orders = List.of();
}


