package com.loopings_stmts;

import java.util.Scanner;

public class Sum_of_num {
	
	int sumofnumber(int s) {
		int sum = 0;
		for (int i = 0; i <= s; i++) {
		sum = sum + i;
		}
		System.out.println("sum of given numeber is :" + sum);

		return sum; 
	}

	 void main(String[] args) {
		System.out.println("Enter a number ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int sum = sumofnumber(num);	
		
	 }

}
