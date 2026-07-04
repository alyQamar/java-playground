package com.alyqamar.sealedTypes.interfaces;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public record CreditCard(String cardNumber) implements Payment {
    private static final Logger log = LoggerFactory.getLogger(CreditCard.class);

    @Override
    public void processPayment(int amount) {
        log.info("processing amount {} using cc {} ", amount, cardNumber);

    }
}
