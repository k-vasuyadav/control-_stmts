	package com.controlstmts;
	
	import java.util.Scanner;
	
	/*1. Take candidate age as input.
	2. Take qualification as input.
	3. Take technical score as input.
	4. Check age eligibility.
	5. If age is eligible, check qualification.
	6. If qualification is eligible, check technical score.
	7. Display the appropriate result.*/
	
	public class Naukri_poc {
	
		 void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("Hello!! please Enter your name:");
	       String name=sc.nextLine();
			System.out.println("Hi!!" +name+ " :");
	
			System.out.println("Enter your age:");
	
			int age=sc.nextInt();
			if (age>=18) {
				System.out.println("Enter your heighest Qulification:");
				String qu=sc.next();
				if(qu.equalsIgnoreCase("btech")) {
					System.out.println("enter your technical score :");
					int ts=sc.nextInt();
	                  if(ts>=60) {
	                	  System.out.println("Congrts you have cleared the technical round");
	                 	  
	                	  }
	                	  else {
	                	  System.out.println("Im sorry your technical score low better luck next time");
	                  }
					
				}
				else {
					System.out.println("Im sorry we need betch qualified students only");
				}
				
				}
			else {
				System.out.println("Im sorry you are under aged");
			}
		 sc.close();
		}
		 
	
	}