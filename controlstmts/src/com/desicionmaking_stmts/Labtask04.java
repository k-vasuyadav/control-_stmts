package com.desicionmaking_stmts;

import java.util.Scanner;

/// Ask for the academic year (1 or 2) and branch 
///("CSE", "ECE"), then use a nested switch to display core subjects.

public class Labtask04 {

	public static void main(String[] args) {
		System.out.println("Enter a your acadamic year");
         Scanner sc=new Scanner(System.in);
         int year=sc.nextInt();
         switch(year){
         case 1 ->{System.out.println("1st year student");
             System.out.println("please select the branch");
           String branch=sc.next().toLowerCase();
         
            switch(branch) {
             case "cse"->{System.out.println("core subjects of the CSE");
                     System.out.println("DSA");
                     System.out.println("CN");
                     System.out.println("DBMS");
                     }
             case"ece"->{System.out.println("core subjects of the ECE");
                         System.out.println("Thermodynamics");
                         System.out.println("BEE");
                         System.out.println("VSLI");
            	 
             }}
               
            }
         }

	}

}
