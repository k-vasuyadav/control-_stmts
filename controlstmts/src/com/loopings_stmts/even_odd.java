package com.loopings_stmts;

import java.util.Scanner;

///2.Write a Java program to print even and odd numbers separately from 1 to N.


public class even_odd {

	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			if(i%2==0 && i!=0) {
				System.out.println(i+" given number is even number");
			}
			
			else {
				System.out.println(i+ " given number is odd number");
			}
			}
		}

}
