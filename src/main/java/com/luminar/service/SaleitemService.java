
package com.luminar.service;

import java.util.List;
import com.luminar.entity.Sale;

public interface SaleitemService {

    void syncSalesFromCustomers();

    List<Sale> getAllSales();

    Sale getSaleById(int saleId);

    void updateSale(Sale sale);

    void deleteSale(int saleId);
}
