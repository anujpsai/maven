package com.devops;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter Basic Salary: ");
        double basicSalary = sc.nextDouble();

        // Calculations
        double hra = basicSalary * 0.20; // 20% HRA
        double da = basicSalary * 0.10;  // 10% DA
        double netSalary = basicSalary + hra + da;

        // Output
        System.out.println("\n----- Salary Details -----");
        System.out.println("Basic Salary : " + basicSalary);
        System.out.println("HRA (20%)    : " + hra);
        System.out.println("DA (10%)     : " + da);
        System.out.println("Net Salary   : " + netSalary);

        sc.close();
    }
}
