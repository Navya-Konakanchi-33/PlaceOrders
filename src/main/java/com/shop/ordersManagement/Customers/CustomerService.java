package com.shop.ordersManagement.Customers;

import java.util.List;


public interface CustomerService {
	Customer addCustomer(Customer customer);

    Customer updateCustomer(Integer id, Customer customer);

    Customer getCustomerById(Integer id);

    List<Customer> getAllCustomers();

}
