package org.example;
import java.util.Scanner;


public class App {
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    Converter converter = new Converter();

    System.out.println("Welcome to the Ounce Conversion Program!");
    System.out.println("How many ounces do you have?");
    int ounces = in.nextInt();

    System.out.println("Thank you! Converting ounces to pounds.");

    System.out.println(ounces + " oz is equivalent to " + converter.toPoundsAndOunces(ounces) + ".");
    System.out.println(ounces + " oz is equivalent to " + converter.toPounds(ounces) + ".");

    System.out.println("Thank you for using the OCP!");


  }
}
