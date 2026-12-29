package com.loopings_stmts;

import java.util.Scanner;

public class Even_odd_sep {

	void even(int num) {
		for (int i = 1; i <= num; i++) {
			if (i % 2 == 0 && i != 0) {
				System.out.println(i+"  even");}
          
		
		else {
		System.out.println(i+ "   oddd");
	}}}

//	void odd(int num) {
//		for (int i = num; i <= num; i++) {
//			if (num%2 !=0)
//				System.out.println(i+" odd");
//
//		}
//	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int num = sc.nextInt();
		even(num);

	}

}
