package com.controlstmts;

import java.util.Scanner;

public class Nthfibbo1 {

	 static void fibbo(int n) {
		int n1 = 0;
		int n2 = 1;
		//System.out.println(n1);
		//System.out.println(n2);
		for (int i = 2; i <= 100; i++) {
			int n3 = n1 + n2;
			//System.out.println(n3);
			n1 = n2;
			n2 = n3;
			if (i == n) {
				System.out.println(n1);
				break;
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
     fibbo(n);
	}
}
