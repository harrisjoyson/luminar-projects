
package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.luminar.entity.Sale;
import com.luminar.repository.SaleitemRepository;
import com.luminar.repository.SaleitemViewRepository;

@Service
public class SaleitemServiceImpl implements SaleitemService {

    @Autowired
    private SaleitemRepository saleitemRepository;

    // Match customers with flowers and insert into sale_items
    @Override
    @Transactional
    public void syncSalesFromCustomers() {

        List<SaleitemViewRepository> details =
                saleitemRepository.getSaleDetails();

        for (SaleitemViewRepository item : details) {

            // Prevent duplicate records
            if (saleitemRepository.existsByCustomerNameAndFlowerId(
                    item.getCustomerName(), item.getFlowerId())) {
                continue;
            }

            Sale sale = new Sale();

            sale.setFlowerId(item.getFlowerId());
            sale.setFlowerName(item.getFlowerName());
            sale.setCustomerName(item.getCustomerName());
            sale.setFlowerWeight(item.getFlowerWeight());
            sale.setRate(item.getRate());
            sale.setAmount(item.getAmount());

            saleitemRepository.save(sale);
        }
    }

    // Display saved records
    @Override
    public List<Sale> getAllSales() {
        return saleitemRepository.findAll();
    }

    // Get one record for editing
    @Override
    public Sale getSaleById(int saleId) {
        return saleitemRepository.findById(saleId).orElse(null);
    }

    // Update record
    @Override
    public void updateSale(Sale sale) {

        Sale existing = saleitemRepository.findById(sale.getSaleId())
                .orElseThrow(() -> new RuntimeException("Sale not found"));

        existing.setFlowerId(sale.getFlowerId());
        existing.setFlowerName(sale.getFlowerName());
        existing.setCustomerName(sale.getCustomerName());
        existing.setFlowerWeight(sale.getFlowerWeight());
        existing.setRate(sale.getRate());

        // Recalculate amount
        existing.setAmount(sale.getFlowerWeight() * sale.getRate());

        saleitemRepository.save(existing);
    }

    // Delete record
    @Override
    public void deleteSale(int saleId) {
        saleitemRepository.deleteById(saleId);
    }
}
