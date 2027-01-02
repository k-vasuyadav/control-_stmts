package com.loopings_stmts;

import java.util.Scanner;

///2. Given a positive integer n (e.g., n = 5), 
/// calculate its factorial (5 * 4 * 3 * 2 * 1 = 120).

public class Factorial {

	public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("enter a number");
	int n=sc.nextInt();
	int fact=1;

	for (int i=n;i>=1;i--) {
		fact=fact*i;
		
	} 
	System.out.println(fact);	
   
       
	}
   
}
