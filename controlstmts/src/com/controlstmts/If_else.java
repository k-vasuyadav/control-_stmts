package com.controlstmts;

import java.util.Scanner;
///Biggest of Two Numbers: Find the largest between two numbers.
public class If_else {

	public static void main(String[] args) {
  
		Scanner sc=new Scanner(System.in);
		System.err.println("enter 1st number  ");
		int a=sc.nextInt();
		System.err.println("enter 2nd number  ");

		int b=sc.nextInt();
		System.err.println("enter 3rd number ");
		int c=sc.nextInt();

		if (a>b&&a>c) {
			System.out.println("The biggest number among three number is a:"+a);
		}
		
		else if(b>c){
			System.out.println("The biggest number among three number is b:"+b);
		}
		else {
			System.out.println("The biggest number among three number is c:"+c);

		}
	}

}
