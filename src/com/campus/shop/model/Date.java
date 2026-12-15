package com.campus.shop.model;

// Our own simple date class. Java also has a class called Date (java.util.Date).
public class Date {
    // fields
    int day;
    int month;
    int year;

    // constructor
    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    // format date as day/month/year
    public String toString() {
        return day + "/" + month + "/" + year;
    }
}
