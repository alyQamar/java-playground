package com.alyqamar.records;

public record Price(double amount, String currency) {
    private static final String USD = "$";
    private static final String EGP = "EGP";

    static Price usd(double amount){
        return new Price(amount, USD);
    }
    static Price egp(double amount){
        return new Price(amount, EGP);
    }
}
