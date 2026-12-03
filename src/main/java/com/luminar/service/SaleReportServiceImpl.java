package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.SalesReportEntity;
import com.luminar.repository.SaleReportRepository;

@Service
public class SaleReportServiceImpl implements SaleReportService {

    @Autowired
    private SaleReportRepository saleReportRepository;

    @Override
    public void syncSalesReport() {

        int count = saleReportRepository.syncSalesReport();

        System.out.println(
            "Sales report records inserted: " + count
        );
    }

    @Override
    public List<SalesReportEntity> getAllSalesReports() {

        return saleReportRepository.findAllByOrderByBillNoDesc();
    }
}