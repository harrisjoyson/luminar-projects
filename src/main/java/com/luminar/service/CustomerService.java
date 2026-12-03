package com.luminar.service;

import java.util.List;

import com.luminar.entity.Customer;
import com.luminar.entity.Flower;

public interface CustomerService {

    void saveCustomer(Customer customer);

    List<Flower> getAllFlowers();
}