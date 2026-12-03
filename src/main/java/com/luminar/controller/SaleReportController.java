package com.luminar.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.luminar.entity.SalesReportEntity;
import com.luminar.service.SaleReportService;

@Controller
public class SaleReportController {

    @Autowired
    private SaleReportService saleReportService;

    @GetMapping("/salesreport")
    public String salesReport(Model model) {

        // Save matching records into sales table
        saleReportService.syncSalesReport();

        // Fetch saved sales records
        List<SalesReportEntity> salesList =
                saleReportService.getAllSalesReports();

        double totalSales = salesList.stream()
                .mapToDouble(SalesReportEntity::getAmount)
                .sum();

        int totalBills = salesList.size();

        model.addAttribute("salesList", salesList);
        model.addAttribute("totalSales", totalSales);
        model.addAttribute("totalBills", totalBills);

        return "salesreport";
    }
}