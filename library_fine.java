package com.codegnan.controlstatements;

import java.util.Scanner;

public class library_fine {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("enter code:");
		int code=scanner.nextInt();
		System.out.println("enter days:");
		int days=scanner.nextInt();
		
		int fine = 0;
		boolean valid = true;
		switch (code) {
		case 1:
			if(days>= 1 && days<=5) {
				fine=days*1;
			}else {
				valid = false;
			}
			break;
			
		case 2:
			if(days>=6 && days<=10) {
				fine = days*2;				
			}else {
				valid= false;
			}
			break;
			
		case 3:
			if(days>=10) {
				fine= days*3;
				
			}else {
				valid=false;
			}
			break;
			
		default :
				valid= false;	
		}   
				
		if(valid) {
			System.out.println(fine);
		}else {
			System.out.println("invalid code");
		}

	}
}