package com.arcentales.currencyconverter.models;

public enum Currency {
    USD("US Dollar", "United States"),
    EUR("Euro", "European Union"),
    GBP("British Pound", "United Kingdom"),
    JPY("Japanese Yen", "Japan"),
    AUD("Australian Dollar", "Australia"),
    CAD("Canadian Dollar", "Canada"),
    CHF("Swiss Franc", "Switzerland"),
    CNY("Chinese Yuan", "China"),
    MXN("Mexican Peso", "Mexico"),
    BRL("Brazilian Real", "Brazil"),
    ARS("Argentine Peso", "Argentina"),
    COP("Colombian Peso", "Colombia"),
    CLP("Chilean Peso", "Chile"),
    PEN("Peruvian Sol", "Peru"),
    INR("Indian Rupee", "India");

    private final String name;
    private final String country;

    Currency(String name, String country) {
        this.name = name;
        this.country = country;
    }

    public static Currency fromCode(String code) {
        for (Currency currency : values()) {
            if (currency.name().equalsIgnoreCase(code)) {
                return currency;
            }
        }
        throw new IllegalArgumentException("Invalid currency code: " + code);
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getCode() {
        return this.name();
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s)", getCode(), name, country);
    }
}
