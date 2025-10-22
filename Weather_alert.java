package com.codegnan.controlstatements;

import java.util.Scanner;

public class Weather_alert {

	public static void main(String[] args) {
	
		Scanner scanner = new Scanner(System.in);
		
        System.out.println("enter the code:");
        int code = scanner.nextInt();
        
        System.out.println("enter the temperature:");
        int temp = scanner.nextInt();    

        switch (code) {
            case 1:
                System.out.println("Sunny");
                break;
            case 2:
                System.out.println("Rainy");
                break;
            case 3:
                if (temp < 10) {
                    System.out.println("Severe Warning");
                } else {
                    System.out.println("Stormy");
                }
                break;
            default:
                System.out.println("Invalid Condition");
        }

        scanner.close();
    }
}
