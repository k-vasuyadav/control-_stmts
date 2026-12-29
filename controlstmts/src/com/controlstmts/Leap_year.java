package com.controlstmts;
///Leap Year: Check whether a given year is a leap year.
import java.util.Scanner;

public class Leap_year {

	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
	
		System.out.println("Enter the year:");
		long year=sc.nextLong();
		if (year % 400 == 0 ||
				(year % 4 == 0 && year % 100 != 0)) {
			System.out.println("It is leap year");
			
		}
		else {
			System.out.println("It is a not leap year");
		}
	}

}
