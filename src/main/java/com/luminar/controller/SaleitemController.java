
package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.luminar.entity.Sale;
import com.luminar.service.SaleitemService;

@Controller
public class SaleitemController {

    @Autowired
    private SaleitemService saleitemService;

    // Display sale items
    @GetMapping("/saleitem")
    public String saleitem(Model model) {

        // Automatically match flowers and customers
        // and save new matching rows into sale_items
        saleitemService.syncSalesFromCustomers();

        // Fetch saved sale_items
        model.addAttribute("saleitem",
                saleitemService.getAllSales());

        return "saleitem";
    }

    // Open edit page
    @GetMapping("/saleitem/edit/{id}")
    public String editSale(@PathVariable int id, Model model) {

        Sale sale = saleitemService.getSaleById(id);

        if (sale == null) {
            return "redirect:/saleitem";
        }

        model.addAttribute("sale", sale);
        return "editSale";
    }

    // Update sale
    @PostMapping("/saleitem/update")
    public String updateSale(@ModelAttribute Sale sale) {

        saleitemService.updateSale(sale);

        return "redirect:/saleitem";
    }

    // Delete sale
    @PostMapping("/saleitem/delete/{id}")
    public String deleteSale(@PathVariable int id) {

        saleitemService.deleteSale(id);

        return "redirect:/saleitem";
    }
}
