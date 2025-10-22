package com.codegnan.controlstatements;

import java.util.Scanner;

public class Company_awards_bonous {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("enter role code:");
		int code = scanner.nextInt();
		System.out.println("enter role salary:");
		int salary = scanner.nextInt();
		 int bonus;
		 switch(code) {
		 	case 1: 
		 		bonus= salary * 10/100;
		 		System.out.println(bonus);
		 		break;
		 	case 2: 
		 		bonus= salary * 5/100;
		 		System.out.println(bonus);
		 		break;
		 	case 3:
		 		System.out.println(500);
		 		break;
            default:
                System.out.println("Invalid Role");
        }

        scanner.close();
    }
}
