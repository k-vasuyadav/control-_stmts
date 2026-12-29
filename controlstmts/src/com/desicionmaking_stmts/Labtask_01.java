package com.desicionmaking_stmts;

import java.util.Scanner;

/* First, ask the user to choose a category 
(1. Veg, 2. Non-Veg). Inside each case, use a nested switch to let them pick one specific dish and
 print its final price.*/

public class Labtask_01 {

	public static void main(String[] args) {
		System.out.println("welcome to family Dhaba");
		Scanner sc = new Scanner(System.in);
		System.out.println("choose the catogery");
		System.out.println("veg");
		System.out.println("non veg");

		String yn;
		String cato = sc.nextLine().toLowerCase();
		double Total = 0;
		do {
			switch (cato) {
			case "veg" -> {
				double total_bill = 0;
				do{
				System.out.println("veg items menu");
				
				System.out.println("veg biryani");
				System.out.println("panner biryani");

				System.err.println("Please select the item");

				String items = sc.nextLine();

				switch (items) {
				case "veg biryani" -> {
					System.out.println("hgftf");
					double vegbiryani_price = 320;
					System.out.println("veg-biryani price:" + vegbiryani_price);
					total_bill = total_bill + vegbiryani_price;

				}
				case "panner biryani" -> {
					System.out.println("hgftfhghghgf");
					double pannerbiryani_price = 450;
					System.out.println("panner- biryani price:" + pannerbiryani_price);
					total_bill = total_bill + pannerbiryani_price;
				}
				default -> System.out.println("ENTERD ITEM IS NOT AVAILBLE IN THE DHABA");
				}
				System.out.println("Do you want to continue with another category ..? Click Y for Yes N for No");
				
				
			
			case "non veg" -> {
				double total_bill = 0;
				String nv="";
				do {
					System.out.println("Non-veg items menu:");
				System.out.println("Chiken dum biryani");
				System.out.println("mutton biryani:");
				System.out.println("Please select the item");
				String items = sc.next();

				switch (items) {
				case "Chiken dum biryani" -> {
					double chiken_biryani = 175;
					System.out.println("chiken biryani:" + chiken_biryani);
					total_bill = total_bill + chiken_biryani;

				}
				case "mutton biryani" -> {
					double mutton_biryani = 300;
					System.out.println("mutton biryani price:" + mutton_biryani);
					total_bill = total_bill + mutton_biryani;
					}
				
				default -> System.out.println("ENTERD ITEM IS NOT AVAILBLE IN THE DHABA1");


				
				System.out.println(" do you wan to continue non veg- items");
				  nv= sc.next();
				} 
				}while (nv.equalsIgnoreCase("yes"));
				System.out.println("Total non-veg Price : " + total_bill );
			


				}

				System.out.println("Do you want to continue with another category ..? Click Y for Yes N for No");
				yn = sc.next();

			}
			} while (yn.equalsIgnoreCase("y"));
		      System.out.println("your subtotal is :"+ Total);

	}

}}
