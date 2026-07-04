package com.alyqamar.sealedTypes.abstractClass;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CreditCard extends Payment {

    private static final Logger log = LoggerFactory.getLogger(CreditCard.class);

    @Override
    public void process(int amount) {
        log.info("Credit process amount = " + amount);
    }
}
