package com.example.currencyratesapp;
public class CurrencyRate {

    private final String currencyCode;
    private final double rate;

    public CurrencyRate(String currencyCode, double rate) {
        this.currencyCode = currencyCode;
        this.rate = rate;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public double getRate() {
        return rate;
    }

    @Override
    public String toString() {
        // How it will show in the list (text)
        return currencyCode + " - " + rate;
    }
}
