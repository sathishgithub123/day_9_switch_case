package com.codegnan.controlstatements;

import java.util.Scanner;

public class canteen_system {

	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);
		
		int teaprice=10;
		int coffeeprice=15;
		int samosaprice=20;
		
		int teaquantity = 0;
		int coffeequantity=0;
		int samosaquantity=0;
		
		int choice;
		
		do {
            System.out.println("||=========== CANTEEN MENU ===========||");
            System.out.println("1. View Menu");
            System.out.println("2. Order Items");
            System.out.println("3. View Bill");
            System.out.println("4. Checkout and Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            
            switch(choice) {
            case 1:
            	System.out.println("\n--- MENU ---");
            	System.out.println("1.  tea  - 10");
            	System.out.println("2.  coffee -15");
            	System.out.println("3. samosa  - 20");
            	break;
            	
            case 2:
            	System.out.println("enter the item nuber (1-3):");
            	int item= scanner.nextInt();
            	System.out.println("enter quantity");
            	int quantity =scanner.nextInt();
            	
            	if(quantity <=0) {
            		System.out.println("quantity must be greater than o.");
            		break;
            	}
            	
            	if(item == 1) {
            		teaquantity += quantity;
            		System.out.println(quantity + " Tea(s) added.");
            	}else if (item == 2) {
                        coffeequantity += quantity;
                        System.out.println(quantity + " Coffee(s) added.");
            	}else if (item == 3 ) {
                    samosaquantity += quantity;
                    System.out.println(quantity + " samosa(s) added.");	
            	}
            	break;
            	
            case 3:
            	System.out.println("--- BILL ---");
            	int coffeetotal = coffeequantity * coffeeprice;
            	int teatotal = teaquantity*teaprice ;
            	int samosatotal = samosaquantity *samosaprice;
            	int subtotal = teatotal + coffeetotal + samosatotal;
                double tax = subtotal * 0.05;
                double total = subtotal + tax;
           
                if (subtotal == 0) {
                     System.out.println("No items ordered yet.");
                } else {
                        if (teaquantity > 0) System.out.println("Tea x" + teaquantity + " = ₹" + teatotal);
                        if (coffeequantity > 0) System.out.println("Coffee x" + coffeequantity + " = ₹" + coffeetotal);
                        if (samosaquantity > 0) System.out.println("Samosa x" + samosaquantity + " = ₹" + samosatotal);

                        System.out.println("Subtotal =" + subtotal);
                        System.out.println("Tax = " + tax);
                        System.out.println("Total = " + total);

                    }
                    break;

             case 4:
                    System.out.println("Thank you! Exiting system.");
                    break;

            default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        scanner.close();
    }
}