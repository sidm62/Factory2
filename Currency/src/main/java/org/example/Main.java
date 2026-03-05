package org.example;

import org.example.controller.CurrencyController;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        CurrencyController controller = new CurrencyController();
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("From currency (e.g. USD): ");
            String from = scanner.nextLine();

            System.out.print("To currency (e.g. EUR): ");
            String to = scanner.nextLine();

            System.out.print("Amount: ");
            double amount = scanner.nextDouble();

            double result = controller.convert(from, to, amount);

            System.out.println("Converted amount: " + result);

        } catch (RuntimeException e) {
            System.out.println("Error: Unable to retrieve exchange rates from database.");
        } catch (Exception e) {
            System.out.println("Invalid input.");
        } finally {
            scanner.close();
        }
    }
}