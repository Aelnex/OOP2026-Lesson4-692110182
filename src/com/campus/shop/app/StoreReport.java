package com.campus.shop.app;

// Task 4: import our Date
import com.campus.shop.model.Date;

// Task 4: StoreReport in app package
public class StoreReport {
    // Task 4: fields
    String storeName;
    Date saleDay;                        // Task 4: OUR Date
    static int reportsPrinted = 0;

    // Task 4: constructor
    StoreReport(String storeName, Date saleDay) {
        this.storeName = storeName;
        this.saleDay = saleDay;
    }

    // Task 4: print report header
    void printHeader() {
        System.out.println("=== " + storeName + " (" + saleDay + ") ===");
        reportsPrinted++;
    }

    // Task 4: print report footer
    void printFooter() {
        System.out.println("Reports printed: " + reportsPrinted);
    }

    long printedAtMillis() {
        return new java.util.Date().getTime();   // Task 4: Java's Date, full name
    }

    static int getReportsPrinted() {
        return reportsPrinted;
    }
}
