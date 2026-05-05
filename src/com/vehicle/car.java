package com.vehicle;

public class car implements rentable {
	String brand;
	int dailyRate = 1000;
	int totalRent;
	
	public car(String brand) {
		this.brand = brand;

	}
	public void calculateRent(int days) {
		totalRent = days*dailyRate;
		System.out.println("Total Rent for " + days +"days : $"+totalRent);
	}
	public void displayDetails() {
		System.out.println("Car Brand: " + brand);
	}

}
