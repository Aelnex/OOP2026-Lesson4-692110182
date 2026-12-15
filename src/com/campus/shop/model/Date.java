package com.campus.shop.model;

// Task 1: model package - our own simple date class
public class Date {
    // Task 1: fields
    int day;
    int month;
    int year;

    // Task 2: public constructor
    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    // Task 2: format date as day/month/year
    public String toString() {
        return day + "/" + month + "/" + year;
    }
}
