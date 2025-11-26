package com.arcentales.currencyconverter.services;

import com.arcentales.currencyconverter.config.ApiConfig;
import com.arcentales.currencyconverter.models.ExchangeRateResponse;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class ExchangeRateService {
    private final HttpClient httpClient;
    private final Gson gson;

    public ExchangeRateService() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
        this.gson = new Gson();
    }

    public ExchangeRateResponse convertCurrency(String fromCurrency, String toCurrency, double amount)
            throws IOException, InterruptedException {

        String url = ApiConfig.getConversionUrl(fromCurrency, toCurrency, amount);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            try {
                ExchangeRateResponse exchangeResponse = gson.fromJson(response.body(), ExchangeRateResponse.class);

                if (!exchangeResponse.isSuccess()) {
                    throw new RuntimeException("API Error: " + exchangeResponse.getErrorType());
                }

                return exchangeResponse;
            } catch (JsonSyntaxException e) {
                throw new RuntimeException("Error parsing API response: " + e.getMessage());
            }
        } else {
            throw new RuntimeException("HTTP Error: " + response.statusCode() + " - " + response.body());
        }
    }

    public double getExchangeRate(String fromCurrency, String toCurrency)
            throws IOException, InterruptedException {

        ExchangeRateResponse response = convertCurrency(fromCurrency, toCurrency, 1.0);
        return response.getConversionRate();
    }
}