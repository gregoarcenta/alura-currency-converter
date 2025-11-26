package com.arcentales.currencyconverter.config;

public class ApiConfig {
    public static final String API_KEY = "3570edc686673fdc75042308";
    public static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    public static String getConversionUrl(String fromCurrency, String toCurrency, double amount) {
        return BASE_URL + API_KEY + "/pair/" + fromCurrency + "/" + toCurrency + "/" + amount;
    }

    public static String getLatestRatesUrl(String baseCurrency) {
        return BASE_URL + API_KEY + "/latest/" + baseCurrency;
    }
}
