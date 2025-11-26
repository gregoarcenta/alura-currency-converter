package com.arcentales.currencyconverter.models;

import com.google.gson.annotations.SerializedName;

public class ExchangeRateResponse {
    @SerializedName("result")
    private String result;

    @SerializedName("base_code")
    private String baseCode;

    @SerializedName("target_code")
    private String targetCode;

    @SerializedName("conversion_rate")
    private double conversionRate;

    @SerializedName("conversion_result")
    private double conversionResult;

    @SerializedName("error-type")
    private String errorType;

    // Getters
    public String getResult() {
        return result;
    }

    public String getBaseCode() {
        return baseCode;
    }

    public String getTargetCode() {
        return targetCode;
    }

    public double getConversionRate() {
        return conversionRate;
    }

    public double getConversionResult() {
        return conversionResult;
    }

    public String getErrorType() {
        return errorType;
    }

    public boolean isSuccess() {
        return "success".equalsIgnoreCase(result);
    }

    @Override
    public String toString() {
        return "ExchangeRateResponse{" +
               "result='" + result + '\'' +
               ", baseCode='" + baseCode + '\'' +
               ", targetCode='" + targetCode + '\'' +
               ", conversionRate=" + conversionRate +
               ", conversionResult=" + conversionResult +
               '}';
    }
}