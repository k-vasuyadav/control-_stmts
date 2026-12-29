package com.controlstmts;

import java.util.Scanner;

/*Student Grades: Display grades based on marks:
	- 90 and above – Grade A
	- 75–89 – Grade B
	- 50–74 – Grade C
	- Below 50 – Fail*/

public class Student_marks {
	 void main(String[] args) {
		 Scanner sc= new Scanner(System.in);
		System.out.println("Enter Student Marks");
	 double marks= sc.nextDouble();
	if (marks>=90) {
		System.out.println("GRADE A");
	}
	else if (marks<=89 && marks>=75) {
		System.out.println("GRADE B");
		}
	else if (marks<=74 && marks>=50) {
		System.out.println("GRADE C");
		
	}
	else{
		System.err.println("fail");

	}

}}
