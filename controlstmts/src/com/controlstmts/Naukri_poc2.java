package com.controlstmts;

import java.util.Scanner;

/*1. What is your full name?
2. What is your age?
3. What is your highest qualification?
4. Which branch did you complete?
5. What is your graduation percentage?
6. Are you a fresher or experienced? 
7. If experienced, how many months/years of experience do you have?
8. Which company did you previously work for?
9. What is your current/previous CTC?
10. What is your expected CTC?*/
public class Naukri_poc2 {
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("please enter your full name ");
		String name=sc.nextLine();
		System.out.println("hii,"+name);
		System.out.println("please enter your age:"+ name);
		int age =sc.nextInt();
		System.out.println("please enter your highest qualification?");
		String qc=sc.next();
		if (qc.equalsIgnoreCase("btech")){
			System.out.println("Which branch did you complete btech?");
			String br=sc.next();
			System.out.println("What is your graduation percentage?");
			String pc=sc.next();
			System.out.println("Are you a fresher or experienced? ");
             String ep=sc.next();
             if (ep.equalsIgnoreCase("fresher")) {
            	 System.out.println("okay no problem");
             }
             else if(ep.equalsIgnoreCase("experienced")) {
            	 System.out.println("can you please enter your old organization name:");
              String or=sc.next();
         	 System.out.println("What is your current/previous CTC?");
                  int ctc=sc.nextInt();
              	 System.out.println("Okay:"+name);
             	 System.out.println("What is your expected CTC?");
             	 long ec=sc.nextLong();

                  
          }
            
		} else {
		  System.out.println("Im sorry we are hiring only btech students");
		}



	}

}
