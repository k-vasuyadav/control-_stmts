package com.loopings_stmts;

import java.util.Scanner;

public class Fibbonaci_series {

	public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter a number upto where you want fs");
    int n=sc.nextInt();
     int first=0;
     int second=1;
    
    for (int i=0;i<=n;i++) {
    	System.out.println(first + "");

      int sum=first+second;
          first=second;
          second=sum;
    }      
	}

}
