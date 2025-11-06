package com.jewellery.shop;

import com.jewellery.shop.models.Bill;
import com.jewellery.shop.models.Customer;
import com.jewellery.shop.models.Product;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AppState implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<Product> products = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    private final List<Bill> bills = new ArrayList<>();

    public List<Product> getProducts() { return products; }
    public List<Customer> getCustomers() { return customers; }
    public List<Bill> getBills() { return bills; }

    public double totalSales() {
        return bills.stream().mapToDouble(Bill::getTotalAmount).sum();
    }

    public double totalStockValue() {
        return products.stream().mapToDouble(p -> p.getPrice() * p.getQuantity()).sum();
    }
}
