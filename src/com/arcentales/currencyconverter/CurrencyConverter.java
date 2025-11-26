package com.arcentales.currencyconverter;

import com.arcentales.currencyconverter.services.CurrencyConverterService;
import com.arcentales.currencyconverter.utils.ConsoleMenu;

public class CurrencyConverter {
    public static void main(String[] args) {
        try {
            CurrencyConverterService converterService = new CurrencyConverterService();
            ConsoleMenu menu = new ConsoleMenu(converterService);
            menu.start();
        } catch (Exception e) {
            System.err.println("Error initializing application: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
