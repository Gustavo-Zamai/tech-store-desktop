package com.sistema.gestao.loja.bs.model;

public class Sale {

    private int id;
    private Customer customer;
    private String saledAt;
    private double total;
    private String paymentMethod;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getSaledAt() {
        return saledAt;
    }

    public void setSaledAt(String saledAt) {
        this.saledAt = saledAt;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}
