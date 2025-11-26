package com.arcentales.currencyconverter.utils;

import com.arcentales.currencyconverter.models.Currency;

import java.util.Scanner;

public record InputValidator(Scanner scanner) {

    public int getMenuOption(int min, int max) {
        while (true) {
            try {
                System.out.print("Enter your choice: ");
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    System.out.println("Input cannot be empty. Please try again.");
                    continue;
                }

                int option = Integer.parseInt(input);

                if (option >= min && option <= max) {
                    return option;
                } else {
                    System.out.printf("Please enter a number between %d and %d.%n", min, max);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public double getAmount() {
        while (true) {
            try {
                System.out.print("Enter amount to convert: ");
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    System.out.println("Amount cannot be empty. Please try again.");
                    continue;
                }

                double amount = Double.parseDouble(input);

                if (amount > 0) {
                    return amount;
                } else {
                    System.out.println("Amount must be greater than zero.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a valid number.");
            }
        }
    }

    public Currency getCurrencyChoice(String prompt) {
        System.out.println("\n" + prompt);
        displayCurrencies();

        int choice = getMenuOption(1, Currency.values().length);
        return Currency.values()[choice - 1];
    }

    private void displayCurrencies() {
        Currency[] currencies = Currency.values();
        for (int i = 0; i < currencies.length; i++) {
            System.out.printf("%2d. %s%n", i + 1, currencies[i]);
        }
    }

    public boolean confirmAction(String message) {
        System.out.print(message + " (y/n): ");
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("y") || input.equals("yes");
    }
}