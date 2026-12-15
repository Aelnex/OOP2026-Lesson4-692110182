package com.campus.shop.model;

// Task 1: model package
public class Shop {
    // Task 1: fields
    String name;
    Product[] items;
    int count;

    // Task 2: public constructor
    public Shop(String name) {
        this.name = name;
        this.items = new Product[5];
        this.count = 0;
    }

    // Task 2: public addProduct
    public boolean addProduct(Product p) {
        if (count >= items.length) {
            return false;
        }
        items[count] = p;
        count++;
        return true;
    }

    // Task 1: calculate total stock value
    double totalStockValue() {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += items[i].totalValue();
        }
        return sum;
    }

    // Task 1: find product by code
    Product findByCode(String code) {
        for (int i = 0; i < count; i++) {
            if (items[i].code.equals(code)) {
                return items[i];
            }
        }
        return null;
    }

    // Task 1: print all products
    void printAll() {
        for (int i = 0; i < count; i++) {
            items[i].printInfo();
        }
    }

    // Task 2: public printSummary
    public void printSummary() {
        System.out.println("Shop: " + name + " (" + count + " products)");
        System.out.println("Total stock value: " + totalStockValue() + " THB");
    }
}
