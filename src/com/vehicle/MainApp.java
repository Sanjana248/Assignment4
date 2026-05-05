package com.vehicle;
 
import java.util.Scanner;
 
public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Enter Car Brand: ");
        String carBrand = sc.nextLine();
        System.out.print("Enter days for Car: ");
        int carDays = sc.nextInt();
        sc.nextLine();
 
        System.out.print("Enter Bike Brand: ");
        String bikeBrand = sc.nextLine();
        System.out.print("Enter days for Bike: ");
        int bikeDays = sc.nextInt();
 
        car car = new car(carBrand);
        bike bike = new bike(bikeBrand);
 
        car.displayDetails();
        car.calculateRent(carDays);
 
        System.out.println();
 
        bike.displayDetails();
        bike.calculateRent(bikeDays);
 
        sc.close();
    }
}