package com.desicionmaking_stmts;

import java.util.Scanner;

public class Switch_case {

	public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     String dc="";
   do {
	   System.out.println("Enter a value of a");
   int a=sc.nextInt();
   System.out.println("Enter a value of b");
   int b=sc.nextInt();

   System.out.println("Enter the Symbols which opertaion you want to perform");
   System.out.println("+ - addition");
   System.out.println("- - differnce");
   System.out.println("* - product");
   System.out.println(" - coeffcient");
   System.out.println("/ - remainder");


   String op=sc.next();
   switch(op){
    
   case"+"-> System.out.println("addition of given two number:"+(a+b));
   case"-"-> System.out.println("difference of given two number:"+(a-b));
   case"*"-> System.out.println("product of given two number:"+a*b);
   case"%"-> System.out.println("coeffcient  of given two number:"+a%b);
   case"/"-> System.out.println("remainder of given two number:"+a/b);
    default-> System.out.println("Enter a valid symbol ");
   }
   System.err.println("do you want to continue operation? click yes to continue no for exit");
   
      dc=sc.next();
    	 
     
   }while(dc.equalsIgnoreCase("y"));
   System.out.println("Existing the pannal");
   sc.close();
	}

}
