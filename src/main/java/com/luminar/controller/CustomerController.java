package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.luminar.entity.Customer;
import com.luminar.service.CustomerService;

@Controller
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Open Add Customer page
    @GetMapping("/index")
    public String index(Model model) {

        model.addAttribute("flowers",
                customerService.getAllFlowers());

        return "index";
    }

    // Save customer
    @PostMapping("/save-customer")
    public String saveCustomer(Customer customer) {

        customerService.saveCustomer(customer);

        return "redirect:/index";
    }
}