package com.alyqamar.sealedTypes.abstractClass;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        processPayment(new Cash());
        processPayment(new CreditCard());
    }
    public static void processPayment(Payment payment) {
        payment.process(1000);
    }
}
