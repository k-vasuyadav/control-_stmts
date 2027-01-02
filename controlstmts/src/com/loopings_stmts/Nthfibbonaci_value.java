package com.loopings_stmts;

import java.util.Scanner;

public class Nthfibbonaci_value {

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();

		fibbo(n);
		int sum=fibbo1(n);
		System.out.println("fact fibb : " + sum);
	}

	void fibbo(int n) {
		int n1 = 0;
		int n2 = 1;
		System.out.println(n1);
		System.out.println(n2);
		for (int i = 0; i <= n; i++) {
			int n3 = n1 + n2;
			System.out.println(n3);
			n1 = n2;
			n2 = n3;

		}
	}

	int fibbo1(int n) {
		int fact = 1;
		if (n == 0 || n == 1) {
			return 1;
		} 
			return n * fibbo1(n - 1);
		

	}

}