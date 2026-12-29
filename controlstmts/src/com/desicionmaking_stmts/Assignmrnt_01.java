
package com.desicionmaking_stmts;

import java.util.Scanner;

public class Assignmrnt_01 {

    public static void main(String[] args) {

        System.out.println("Welcome to Family Dhaba");

        Scanner sc = new Scanner(System.in);

        double Total = 0;
        StringBuilder bill=new StringBuilder();
        String billm="";
        String yn;

        do {

            System.out.println("\nChoose the category");
            System.out.println("1. Veg");
            System.out.println("2. Non-Veg");

            String cato = sc.nextLine().toLowerCase();

            switch (cato) {

                // VEG CATEGORY
                case "veg" -> {

                    String moreItems;

                    do {

                        System.out.println("Veg Items Menu");
                        System.out.println("1. Veg Biryani");
                        System.out.println("2. Paneer Biryani");

                        System.out.println("Please select the item");

                        String items = sc.nextLine().toLowerCase();

                        switch (items) {

                            case "veg biryani" -> {

                                double price = 320;

                                System.out.println("Veg Biryani Price: " + price);

                                System.out.println("Enter quantity:");
                                int qty = sc.nextInt();
                                sc.nextLine();

                                double amount = price * qty;

                                Total = Total + amount;
                                bill.append("veg biryani")
                                    .append(qty)
                                    .append("    rs")
                                    .append(amount);
                            }

                            case "paneer biryani" -> {

                                double price = 450;

                                System.out.println("Paneer Biryani Price: " + price);

                                System.out.println("Enter quantity:");
                                int qty = sc.nextInt();
                                sc.nextLine();

                                double amount = price * qty;

                                Total = Total + amount;
                                bill.append("panneer biryani    ")
                                .append(    qty)
                                .append("     Rs.  ")
                                .append(     amount);
                            }

                            default -> System.out.println("Item not available");
                        }

                        System.out.println("Do you want another Veg item? (yes/no)");

                        moreItems = sc.nextLine();

                    } while (moreItems.equalsIgnoreCase("yes"));

                }

                // NON-VEG CATEGORY
                case "non veg" -> {

                    String moreItems;

                    do {

                        System.out.println("\nNon-Veg Items Menu");
                        System.out.println("1. Chicken Dum Biryani");
                        System.out.println("2. Mutton Biryani");

                        System.out.println("Please select the item");

                        String items = sc.nextLine().toLowerCase();

                        switch (items) {

                            case "chicken dum biryani" -> {

                                double price = 175;

                                System.out.println("Chicken Biryani Price: " + price);

                                System.out.println("Enter quantity:");
                                int qty = sc.nextInt();
                                sc.nextLine();

                                double amount = price * qty;

                                Total = Total + amount;
                                bill.append("chicken dum biryani     ")
                                .append(       qty)
                                .append("          rs")
                                .append(    amount)
                                .append("\n");
                            }

                            case "mutton biryani" -> {

                                double price = 300;

                                System.out.println("Mutton Biryani Price: " + price);

                                System.out.println("Enter quantity:");
                                int qty = sc.nextInt();
                                sc.nextLine();

                                double amount = price * qty;

                                Total = Total + amount;
                                billm=bill+"mutton biryani     "+qty    +"    Rs."+amount+"\n";}

                            default -> System.out.println("Item not available");
                        }

                        System.out.println("Do you want another Non-Veg item? (yes/no)");

                        moreItems = sc.nextLine();

                    } while (moreItems.equalsIgnoreCase("yes"));

                }

                default -> System.out.println("Invalid category selected");

            }

            // ASK FOR ANOTHER CATEGORY
            System.out.println("\nDo you want to order in any other category  else? (yes/no)");

            yn = sc.nextLine();

        } while (yn.equalsIgnoreCase("yes"));

        System.out.println("\n========== FINAL BILL ==========");
        System.out.println("FOODITEM        QTY         AMOUNT");
        
        System.out.println(bill);
        System.out.println(billm);
        System.out.println("Your Total Bill is: " + Total);
        System.out.println("Thank you for visiting Family Dhaba!");

        sc.close();
    }
}
