package com.example.learning_shivam.design_patterns.bheavioural.strategy;

public class WithoutStrategy {
    public static void main(String[] args) {
        PaymentService ws = new PaymentService("CC");
        ws.pay(23.3f);
    }
}

class PaymentService {
    private String paymentMethod;

    public PaymentService(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    void pay(float amount) {
        if ("CC".equals(paymentMethod)) {
            System.out.println("Paying via Credit card");
        } else if ("NetBanking".equals(paymentMethod)) {
            System.out.println("Paying via Net Banking");
        } else {
            throw new IllegalArgumentException("No payment method found");
        }

    }
}
