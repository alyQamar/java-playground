package com.alyqamar.sealedTypes.interfaces;

public sealed interface Payment permits CreditCard, Paypal  {

    void processPayment(int amount);
}
