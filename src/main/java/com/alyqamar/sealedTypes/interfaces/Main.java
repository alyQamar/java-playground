package com.alyqamar.sealedTypes.interfaces;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        processPayment(new CreditCard("123-564-982"));
        processPayment(new Paypal("aly@gmail.com"));
    }
    public static void processPayment(Payment payment) {
        payment.processPayment(1000);
    }
}
