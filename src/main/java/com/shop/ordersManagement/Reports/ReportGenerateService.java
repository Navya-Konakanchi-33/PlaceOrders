package com.shop.ordersManagement.Reports;

import java.util.List;

import com.shop.ordersManagement.Orders.CustomerOrderReport;



public interface ReportGenerateService {
    List<CustomerOrderReport> getTotalOrdersByCustomer();
    List<CustomerOrderReport> getTop5Customers();
}
