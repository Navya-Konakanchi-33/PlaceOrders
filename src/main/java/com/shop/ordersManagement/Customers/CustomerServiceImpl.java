package com.shop.ordersManagement.Customers;

import java.util.List;
import org.springframework.stereotype.Service;
import com.shop.ordersManagement.Exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/*
 * CustomerImpl provides implementation for 
 * adding new customers
 * updating existing customer details
 * getting single customer & multiple customers
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService{
	
	private final CustomerRepository customerRepo;

	@Override
	public Customer addCustomer(Customer customer) {
		 if (customerRepo.findByEmail(customer.getEmail()).isPresent()) {
	            throw new ResourceNotFoundException("Customer already exists with email: " + customer.getEmail());
	        }
		 log.info("Adding new Customer with name",customer.getName() );

		 return customerRepo.save(customer);
	}

	@Override
	public Customer updateCustomer(Integer id, Customer customer) {
		Customer existingcust = customerRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Customer doesn't Exists with Id:"+id));
		customerRepo.findByEmail(customer.getEmail())
        .filter(c -> !c.getId().equals(id))
        .ifPresent(c -> {
            throw new IllegalArgumentException("Email already in use by another customer");
        });
		existingcust.setEmail(customer.getEmail());
		existingcust.setName(customer.getName());
		existingcust.setPhone(customer.getPhone());
		log.info("customer updated successfully with details:", existingcust.toString());

		return existingcust;
	}

	@Override
	public Customer getCustomerById(Integer id) {
		 return customerRepo.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
	}

	@Override
	public List<Customer> getAllCustomers() {
	    List<Customer> customers = customerRepo.findAll();
	    if (customers.isEmpty()) {
	        throw new ResourceNotFoundException("No products found in the catalog");
	    }
	    log.info("Customers registered or not"+customers.isEmpty());

	    return customers;
	}

}
