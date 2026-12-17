package com.example.learning_shivam.design_patterns.bheavioural.strategy;

public class WithStrategy { // PaymentService.java
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy s) {
        this.paymentStrategy = s;
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }
}

interface PaymentStrategy {// name should be PaymentMethod.java
    void processPayment(float amount);
}

class CreditCard implements PaymentStrategy {

    @Override
    public void processPayment(float amount) {
        System.out.println("Paying via Credit Card with amount " + amount);
    }
}

class PayPal implements PaymentStrategy {

    @Override
    public void processPayment(float amount) {
        System.out.println("Paying via Paypal with amount " + amount);
    }
}

class Client {
    public static void main(String[] args) {
        WithStrategy ws = new WithStrategy();
        // just need to set the strategy of the payment method. its scalable and loosly coupled.
        ws.setPaymentStrategy(new CreditCard());
        ws.getPaymentStrategy().processPayment(344.4f);

    }
}