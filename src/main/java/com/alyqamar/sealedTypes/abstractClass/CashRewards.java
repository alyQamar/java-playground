package com.alyqamar.sealedTypes.abstractClass;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CashRewards extends Cash{
    private static final Logger log = LoggerFactory.getLogger(CashRewards.class);

    @Override
    public void process(int amount) {
        log.info("Cash Rewards process amount = " + amount);
    }
}
