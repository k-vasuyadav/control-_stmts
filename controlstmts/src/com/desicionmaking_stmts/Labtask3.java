package com.desicionmaking_stmts;

import java.util.Scanner;

/// Take a color string ("RED", "YELLOW", "GREEN"—case-insensitive) and print
/// the driving instruction.
public class Labtask3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a colour");

		String colour = sc.next().toUpperCase();
		switch (colour) {
		case "RED" -> System.out.println("STOP");
		case "YELLOW" -> System.out.println("READY TO GO");
		case "GREEN" -> System.out.println("GOO");
		}

	}
}
