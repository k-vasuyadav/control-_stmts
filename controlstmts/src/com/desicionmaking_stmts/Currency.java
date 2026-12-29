package com.desicionmaking_stmts;

import java.util.Scanner;

/// Take an amount in INR and a target currency code ("USD", "EUR", "GBP",
/// "JPY"), then print the converted amount.

public class Currency {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter INR amount");
		double currency=sc.nextDouble();
		System.out.println("Enter the country code in which your want to convert");
		String country = sc.next().toUpperCase();
		switch (country) {
		case "USD" -> {
			System.out.println("Indian ruppess coverting into dollers");
			double dollers = currency / 91.9;
			System.out.println("coverted dollers is:" + dollers);
		}
		case "EUR" -> {
			System.out.println("Indian ruppess coverting into us dollers");
			double Eur = currency / 90.20;
			System.out.println("coverted dollers is:" + Eur);

		}
		case "GBP"->{
			System.out.println("Indian ruppess coverting into uk gpb");
			double gpb = currency / 105.80;
			System.out.println("coverted dollers is:" + gpb);

		}
		case "JPY"->{
			System.out.println("Indian ruppess coverting into japanese yen ");
			double jpy = currency /0.55;
			System.out.println("coverted dollers is:" + jpy);
		
		}
		default -> System.out.println("Entered country is not listed");
		}
		}
	}


