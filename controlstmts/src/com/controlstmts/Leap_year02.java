package com.controlstmts;

//leap year using nested if condition;
import java.util.Scanner;

public class Leap_year02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a year:");
		long year = sc.nextLong();
		if (year % 400 == 0 || year % 4 == 0) {
			if (year % 100 != 0) {
				System.out.println("given year is a leap");
			} else {
				System.out.println("given year is not a leap");

			}
		} else {
			System.out.println("given year is not a leap");

		}
		sc.close();
	}
}
