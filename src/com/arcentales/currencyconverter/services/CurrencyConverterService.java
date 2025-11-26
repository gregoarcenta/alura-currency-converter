package com.arcentales.currencyconverter.services;

import com.arcentales.currencyconverter.models.Currency;
import com.arcentales.currencyconverter.models.ExchangeRateResponse;

import java.io.IOException;

public class CurrencyConverterService {
    private final ExchangeRateService exchangeRateService;

    public CurrencyConverterService() {
        this.exchangeRateService = new ExchangeRateService();
    }

    public ConversionResult convert(Currency fromCurrency, Currency toCurrency, double amount) {
        try {
            ExchangeRateResponse response = exchangeRateService.convertCurrency(fromCurrency.getCode(),
                                                                                toCurrency.getCode(),
                                                                                amount
            );

            return new ConversionResult(true,
                                        fromCurrency,
                                        toCurrency,
                                        amount,
                                        response.getConversionResult(),
                                        response.getConversionRate(),
                                        null
            );

        } catch (IOException e) {
            return new ConversionResult(false,
                                        fromCurrency,
                                        toCurrency,
                                        amount,
                                        0,
                                        0,
                                        "Network error: " + e.getMessage()
            );
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return new ConversionResult(false,
                                        fromCurrency,
                                        toCurrency,
                                        amount,
                                        0,
                                        0,
                                        "Request interrupted: " + e.getMessage()
            );
        } catch (Exception e) {
            return new ConversionResult(false, fromCurrency, toCurrency, amount, 0, 0, "Error: " + e.getMessage());
        }
    }

    public record ConversionResult(boolean success, Currency fromCurrency, Currency toCurrency, double originalAmount,
                                   double convertedAmount, double exchangeRate, String errorMessage) {

        public String getFormattedResult() {
            if (success) {
                return String.format("%.2f %s = %.2f %s (Rate: %.4f)",
                                     originalAmount,
                                     fromCurrency.getCode(),
                                     convertedAmount,
                                     toCurrency.getCode(),
                                     exchangeRate
                );
            } else {
                return "Conversion failed: " + errorMessage;
            }
        }
    }
}