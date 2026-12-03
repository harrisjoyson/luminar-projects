
package com.luminar.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "sale_items")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sale_id")
    private int saleId;

    @Column(name = "flower_id")
    private int flowerId;

    @Column(name = "flower_name")
    private String flowerName;

    @Column(name = "flower_weight")
    private double flowerWeight;

    @Column(name = "rate")
    private double rate;

    @Column(name = "amount")
    private double amount;

    @Column(name = "customer_name")
    private String customerName;

    public Sale() {}

    public int getSaleId() {
        return saleId;
    }

    public void setSaleId(int saleId) {
        this.saleId = saleId;
    }

    public int getFlowerId() {
        return flowerId;
    }

    public void setFlowerId(int flowerId) {
        this.flowerId = flowerId;
    }

    public String getFlowerName() {
        return flowerName;
    }

    public void setFlowerName(String flowerName) {
        this.flowerName = flowerName;
    }

    public double getFlowerWeight() {
        return flowerWeight;
    }

    public void setFlowerWeight(double flowerWeight) {
        this.flowerWeight = flowerWeight;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}
