package com.controlstmts;

import java.util.Scanner;

///9. Vowel or Consonant: Check whether a character is a vowel or consonant.
public class Vowels_const {
	public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter a Alphabet");
       String alphabet = sc.next();
     if(alphabet.equalsIgnoreCase("a")|| alphabet.equalsIgnoreCase("e")||
    		 alphabet.equalsIgnoreCase("i") ||alphabet.equalsIgnoreCase("o")||
    		 alphabet.equalsIgnoreCase("u")) {
         System.out.println("Entered alphabet is vowel");
         }
     else {
         System.out.println("Entered alphabet is consonant");

     }

}}
