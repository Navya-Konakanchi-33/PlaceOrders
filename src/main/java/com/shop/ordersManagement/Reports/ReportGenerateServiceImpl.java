package com.shop.ordersManagement.Reports;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.shop.ordersManagement.Exception.ResourceNotFoundException;
import com.shop.ordersManagement.Orders.CustomerOrderReport;
import com.shop.ordersManagement.Orders.OrderRepo;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/*
 * ReportGEnerateImpl provides implementation for 
 * getting total orders placed by customers
 * getting top 5 customers based on orders count
 */

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ReportGenerateServiceImpl implements ReportGenerateService {

    private final OrderRepo orderRepo;

    @Override
    public List<CustomerOrderReport> getTotalOrdersByCustomer() {
        log.info("Fetching total orders placed by each customer");

        List<CustomerOrderReport> reports = orderRepo.getTotalOrdersByCustomer();

        if (reports == null || reports.isEmpty()) {
            throw new ResourceNotFoundException("No orders found. No customers have placed any orders yet.");
        }

        log.info("Found {} customer order summary records", reports.size());
        return reports;
    }

    @Override
    public List<CustomerOrderReport> getTop5Customers() {
        log.info("Fetching top 5 customers based on number of orders placed");

        List<CustomerOrderReport> top5Customers = orderRepo.findTopCustomers(PageRequest.of(0, 5));

        if (top5Customers == null || top5Customers.isEmpty()) {
            throw new ResourceNotFoundException("No customers found with order history.");
        }

        log.info("Retrieved top {} customers successfully", top5Customers.size());
        return top5Customers;
    }
}
