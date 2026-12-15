package com.campus.shop.model;

public class Product {
    // fields
    String code;
    String name;
    double price;
    int stock;
    String category;

    // shared counter and product id
    static int totalProducts = 0;
    int id;

    // constants
    public static final double VAT = 0.07;
    static final int LOW_STOCK = 5;
    static final int MAX_STOCK = 500;

    // constructors
    public Product(String code, String name, double price, int stock, String category) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
        totalProducts++;
        this.id = totalProducts;
    }

    public Product(String code, String name, double price) {
        this(code, name, price, 0, "General");
    }

    // instance methods
    public void printInfo() {
        System.out.println(code + " " + name + " - " + price + " THB (stock: " + stock + ")");
    }

    double totalValue() {
        return price * stock;
    }

    double priceWithVat() {
        return price * (1 + VAT);
    }

    boolean isLowStock() {
        return stock < LOW_STOCK;
    }

    void restock(int amount) {
        if (amount <= 0) return;
        stock = stock + amount;
        if (stock > MAX_STOCK) stock = MAX_STOCK;
    }

    // static methods
    public static int getTotalProducts() {
        return totalProducts;
    }

    public static Product cheaper(Product a, Product b) {
        if (b.price < a.price) return b;
        return a;
    }
}
