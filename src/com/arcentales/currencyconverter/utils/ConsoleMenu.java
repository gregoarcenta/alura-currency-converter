package com.arcentales.currencyconverter.utils;

import com.arcentales.currencyconverter.models.Currency;
import com.arcentales.currencyconverter.services.CurrencyConverterService;
import com.arcentales.currencyconverter.services.CurrencyConverterService.ConversionResult;

import java.util.Scanner;

public class ConsoleMenu {
    private final CurrencyConverterService converterService;
    private final Scanner scanner;
    private final InputValidator validator;
    private boolean running;

    public ConsoleMenu(CurrencyConverterService converterService) {
        this.converterService = converterService;
        this.scanner = new Scanner(System.in);
        this.validator = new InputValidator(scanner);
        this.running = true;
    }

    public void start() {
        displayWelcome();

        while (running) {
            displayMainMenu();
            int choice = validator.getMenuOption(1, 3);
            handleMenuChoice(choice);
        }

        displayGoodbye();
        scanner.close();
    }

    private void displayWelcome() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   CURRENCY CONVERTER APPLICATION       ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println();
    }

    private void displayMainMenu() {
        System.out.println("\n----------------------------------------");
        System.out.println("              MAIN MENU");
        System.out.println("----------------------------------------");
        System.out.println("1. Convert Currency");
        System.out.println("2. View Supported Currencies");
        System.out.println("3. Exit");
        System.out.println("----------------------------------------");

    }

    private void handleMenuChoice(int choice) {
        switch (choice) {
            case 1:
                performConversion();
                break;
            case 2:
                displaySupportedCurrencies();
                break;
            case 3:
                running = false;
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    private void performConversion() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║        CURRENCY CONVERSION             ║");
        System.out.println("╚════════════════════════════════════════╝");

        Currency fromCurrency = validator.getCurrencyChoice("Select source currency:");
        Currency toCurrency = validator.getCurrencyChoice("Select target currency:");

        if (fromCurrency == toCurrency) {
            System.out.println("\nSource and target currencies are the same!");
            if (!validator.confirmAction("Continue anyway?")) {
                return;
            }
        }

        double amount = validator.getAmount();

        System.out.println("\nConverting... Please wait.");

        ConversionResult result = converterService.convert(fromCurrency, toCurrency, amount);

        displayConversionResult(result);

        if (validator.confirmAction("\nPerform another conversion?")) {
            performConversion();
        }
    }

    private void displayConversionResult(ConversionResult result) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          CONVERSION RESULT             ║");
        System.out.println("╚════════════════════════════════════════╝");

        if (result.success()) {
            System.out.println("\nConversion Successful!");
            System.out.println("----------------------------------------");
            System.out.printf("From:          %.2f %s (%s)%n",
                              result.originalAmount(),
                              result.fromCurrency().getCode(),
                              result.fromCurrency().getName()
            );
            System.out.printf("To:            %.2f %s (%s)%n",
                              result.convertedAmount(),
                              result.toCurrency().getCode(),
                              result.toCurrency().getName()
            );
            System.out.println("----------------------------------------");
            System.out.printf("Exchange Rate: 1 %s = %.4f %s%n",
                              result.fromCurrency().getCode(),
                              result.exchangeRate(),
                              result.toCurrency().getCode()
            );
            System.out.println("----------------------------------------");

        } else {
            System.out.println("\nConversion Failed!");
            System.out.println("----------------------------------------");
            System.out.println("Error: " + result.errorMessage());
        }
    }

    private void displaySupportedCurrencies() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       SUPPORTED CURRENCIES             ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        Currency[] currencies = Currency.values();
        for (int i = 0; i < currencies.length; i++) {
            System.out.printf("%2d. %-4s - %-20s (%s)%n",
                              i + 1,
                              currencies[i].getCode(),
                              currencies[i].getName(),
                              currencies[i].getCountry()
            );
        }

        System.out.println("\n" + currencies.length + " currencies supported");
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    private void displayGoodbye() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   Thank you for using our converter!   ║");
        System.out.println("║          Have a great day!             ║");
        System.out.println("╚════════════════════════════════════════╝\n");
    }
}