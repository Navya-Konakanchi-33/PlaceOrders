package com.shop.ordersManagement.Orders;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;


@Repository
public interface OrderRepo extends JpaRepository<Order, Long> {
    List<Order> findByCustomerId(Integer customerId);
    
    @Query("SELECT new com.shop.ordersManagement.Orders.CustomerOrderReport(c.id, c.name, COUNT(o)) " +
    	       "FROM Order o JOIN o.customer c " +
    	       "GROUP BY c.id, c.name")
	List<CustomerOrderReport> getTotalOrdersByCustomer();
    
    @Query("SELECT new com.shop.ordersManagement.Orders.CustomerOrderReport(c.id, c.name, COUNT(o)) " +
    	       "FROM Order o JOIN o.customer c " +
    	       "GROUP BY c.id, c.name " +         // 👈 add a space at end
    	       "ORDER BY COUNT(o) DESC")
	List<CustomerOrderReport> findTopCustomers(Pageable pageable);
}
