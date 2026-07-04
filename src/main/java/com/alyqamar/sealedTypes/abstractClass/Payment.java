package com.alyqamar.sealedTypes.abstractClass;

public abstract sealed class Payment permits Cash,CreditCard {

    public abstract void process(int amount);
}
