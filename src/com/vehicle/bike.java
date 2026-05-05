package com.vehicle;
 
public class bike implements rentable {
    String brand;
    int dailyRate = 400;
    int totalRent;
 
    public bike(String brand) {
        this.brand = brand;
    }
 
    public void calculateRent(int days) {
        totalRent = days * dailyRate;
        System.out.println("Total Rent for " + days + " days: ₹" + totalRent);
    }
 
    public void displayDetails() {
        System.out.println("Bike Brand: " + brand);
    }
}