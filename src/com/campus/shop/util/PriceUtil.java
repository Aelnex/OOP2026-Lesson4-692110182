package com.campus.shop.util;

// Task 3: import Product for Product.VAT
import com.campus.shop.model.Product;

// Task 3: util package - utility class with only static methods
public class PriceUtil {
    // Task 3: private constructor
    private PriceUtil() { }

    // Task 3: public static withVat
    public static double withVat(double price) {
        return price * (1 + Product.VAT);
    }

    // Task 3: public static applyDiscount
    public static double applyDiscount(double price, int percent) {
        if (percent < 0 || percent > 100) return price;
        return price * (100 - percent) / 100;
    }

    // Task 3: public static toBaht
    public static String toBaht(double amount) {
        return String.format("%.2f THB", amount);
    }
}
