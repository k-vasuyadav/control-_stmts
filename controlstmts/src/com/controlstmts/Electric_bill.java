package com.controlstmts;

import java.util.Scanner;

/* Calculate the total electricity bill based on units consumed:
    • First 50 units: ₹0.50/unit
    • Next 100 units (51–150): ₹0.75/unit
    • Next 100 units (151–250): ₹1.20/unit
    • Above 250 units: ₹1.50/unit*/
public class Electric_bill {

	public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("Enter many unit of electrcity you have used:");
      int units=sc.nextInt();
      if (units>=0 && units<=50) {
    	  System.out.println("Total due of your electric bill is :"+ units*0.50);
    	 }
      else if(units>=51 && units<150) {
    	  System.out.println("Total due of your electric bill is :"+ units*0.75);
      }
      else if(units>=151 && units<250) {
    	  System.out.println("Total due of your electric bill is :"+ units*1.20);
    	   }
      else {
    	  System.out.println("Total due of your electric bill is :"+ units*1.50);

      }
	}

}
