package com.loopings_stmts;

import java.util.Scanner;

public class Sumof_evennum {

	public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter a number for sum of even numbers ");
   int n=sc.nextInt();
	 int sum = 0;

      for(int i=1;i<=n;i++) {
    	  if (i%2==0 && i!=0) {
    		  sum=sum+i;
    	  }
	
	}
	  System.out.println("sum of even numbers is:"+sum);

      System.out.println("Enter a number for sum of odd numbers");

      int n1=sc.nextInt();
	  sum=0;

      for (int i1=1;i1<=n1;i1++) {
    	    if(i1%2!=0) {//i+2
    		  sum= sum+i1;

    	  }

      }
	  System.out.println("sum of odd numbers is:"+sum);

	}

}
