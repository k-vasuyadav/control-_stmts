package com.loopings_stmts;

import java.util.Scanner;

//// Write a Java program to count how many numbers between 1 and N are
/// divisible by 5.

public class Countofnum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int count = 0;

		System.out.println("Enter a number");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {

			if (i % 5 == 0) {
				count++;
				System.out.println("number which are divisible by "
						+ "5 between 1 to given number is: "+i);
			}

		}
    	System.out.println("total count of numbers"+count);

	}
	

}
