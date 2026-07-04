package com.alyqamar.sealedTypes.interfaces;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public record Paypal(String email) implements Payment {
    private static final Logger log = LoggerFactory.getLogger(Paypal.class);

    @Override
    public void processPayment(int amount) {
        log.info("processing amount {} using email {} ", amount, email);

    }
}
