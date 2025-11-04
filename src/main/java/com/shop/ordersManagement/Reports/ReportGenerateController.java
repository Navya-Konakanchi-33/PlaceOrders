package com.shop.ordersManagement.Reports;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shop.ordersManagement.Orders.CustomerOrderReport;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportGenerateController {

    private final ReportGenerateService reportService;

  
    @GetMapping("/total-orders")
    public List<CustomerOrderReport> getTotalOrdersByCustomer() {
        return reportService.getTotalOrdersByCustomer();
    }

   
    @GetMapping("/top-customers")
    public List<CustomerOrderReport> getTop5Customers() {
        return reportService.getTop5Customers();
    }
}
