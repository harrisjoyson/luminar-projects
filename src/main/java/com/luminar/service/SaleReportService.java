package com.luminar.service;

import java.util.List;

import com.luminar.entity.SalesReportEntity;

public interface SaleReportService {

    void syncSalesReport();

    List<SalesReportEntity> getAllSalesReports();
}