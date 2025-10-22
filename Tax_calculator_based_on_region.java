package com.codegnan.controlstatements;

import java.util.Scanner;

public class Tax_calculator_based_on_region {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the code:");
        int code = scanner.nextInt(); 
        System.out.println("enter the income:");
        int income = scanner.nextInt();

        int tax;

        switch (code) {
            case 1: 
                tax = income * 5 / 100;
                System.out.println(tax);
                break;
            case 2: 
                tax = income * 6 / 100;
                System.out.println(tax);
                break;
            case 3: 
                tax = income * 7 / 100;
                System.out.println(tax);
                break;
            case 4:
                tax = income * 8 / 100;
                System.out.println(tax);
                break;
            default:
                System.out.println("Invalid Region");
        }

        scanner.close();
    }
}
