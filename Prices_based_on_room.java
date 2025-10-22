package com.codegnan.controlstatements;

import java.util.Scanner;

public class Prices_based_on_room {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("enter rooms type :");
		int rooms=scanner.nextInt();
		
		System.out.println("enter season:");
		int season=scanner.nextInt();
		
		switch(rooms) {
		case 1:
			switch(season) {
			case 1:
				System.out.println("$100");
				break;
			case 2:
				System.out.println("$80");
				break;
			default:
				System.out.println("invalid input");
			}
		
		break;
		
		case 2:
			switch(season) {
			case 1:System.out.println("$200");
			break;
		case 2:
			System.out.println("$1500");
			break;
		default:
			System.out.println("invalid input");
				
			}
		break;

		default:
			System.out.println("invalid input");
			
			scanner.close();
			}

	}
}






