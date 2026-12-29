package com.controlstmts;

import java.util.Scanner;

public class checking_digits {

	public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter a number:");
        int a =sc.nextInt();
        int count=0;
        if(a==0) {
        	   count=1;
        }else if(a<0){
        	   
        		  a=-a;
        }
        	  

        while (a>0)
        {
        	a=a/10;
        count++;
        	  
        }
        System.out.println("digit count of the given number is :"+count);
	}
	

}
