package com.controlstmts;

import java.util.Scanner;

public class Nth_prime_number {

	public static void main(String[] args) {
		
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter a number");
       int n=sc.nextInt();
 		int pos=0;

       for(int i=2;;i++) {
   		int count=0;


    	for(int j=1;j<=i;j++) {
    		if(i%j==0) {
    			count++;
    		}
    	}
    		if (count==2) {
    			pos++;
     		}

    		
      	       if(pos==n) {
      		System.out.println(n+"prime number is:"+i);
      		break;
      }
    	
    }}}
