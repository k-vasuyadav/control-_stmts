package com.desicionmaking_stmts;

import java.util.Scanner;

public class Week_days {
     static String yn="";
	public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      do{System.out.println("Enter a number ");
       int week=sc.nextInt();
       switch(week) {
       case 1 ->System.out.println("MONDAY");
       case 2 ->System.out.println("TUESDAY");
       case 3 ->System.out.println("WEDNESDAY");
       case 4 ->System.out.println("THURSDAY");
       case 5 ->System.out.println("FRIDAY");
       case 6 ->System.out.println("SATURDAY");
       case 7 ->System.out.println("SUNDAY");
       default ->System.out.println("Invalid number enter");
       }System.out.println("do you want to still want to know week info? enter Y to continue and N to exit");
         yn=sc.next();
       }while(yn.equalsIgnoreCase("y"));
       System.out.println("THANK YOU ");
       }

}
