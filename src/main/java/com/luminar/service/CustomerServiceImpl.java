package com.luminar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Customer;
import com.luminar.entity.Flower;
import com.luminar.repository.CustomerRepository;
import com.luminar.repository.FlowerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private FlowerRepository flowerRepository;
    
    @Autowired
    private SaleitemService saleitemService;

    @Override
    public void saveCustomer(Customer customer) {

        customerRepository.save(customer);
    }

    @Override
    public List<Flower> getAllFlowers() {

        return flowerRepository.findAll();
    }
}