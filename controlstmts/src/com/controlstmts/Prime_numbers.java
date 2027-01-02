package com.controlstmts;

import java.util.Scanner;

public class Prime_numbers {

	void prime(int n) {
		for (int i = 2; i <= n; i++) {
			int count = 0;

			for (int j = 1; j<= i; j++) {
				if ( i % j == 0) {
					count++;
				}
			}
			if (count == 2) {
				System.out.println(i);
			}
		}

	}

      void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
	       prime(n);
  
	}
}