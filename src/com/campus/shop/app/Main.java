package com.campus.shop.app;

// Task 5: imports and import static
import com.campus.shop.model.Product;
import com.campus.shop.model.Shop;
import com.campus.shop.model.Date;
import com.campus.shop.util.PriceUtil;
import static com.campus.shop.util.PriceUtil.toBaht;
import static com.campus.shop.util.PriceUtil.withVat;

// Task 5: Main in app package
public class Main {
    public static void main(String[] args) {
        // Task 6: create products
        Product p1 = new Product("P001", "Notebook", 59.5, 20, "Stationery");
        Product p2 = new Product("P002", "Pen", 15.0);
        Product p3 = new Product("P003", "Bag", 250.0, 3, "Bags");

        // Task 6: print product info and prices
        System.out.println("Products created: " + Product.getTotalProducts());
        System.out.println("Pen with VAT: " + toBaht(withVat(15.0)));
        System.out.println("Bag 20% off: " + toBaht(PriceUtil.applyDiscount(250.0, 20)));
        System.out.print("Cheaper: ");
        Product.cheaper(p1, p2).printInfo();

        // Task 6: create shop and add products
        Shop s = new Shop("Campus Store");
        s.addProduct(p1);
        s.addProduct(p2);
        s.addProduct(p3);
        s.printSummary();

        // Task 6: print store report
        StoreReport r = new StoreReport("Campus Store", new Date(7, 12, 2026));
        r.printHeader();
        r.printFooter();
    }
}
