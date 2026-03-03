package com.poc;

public class InsufficientFundsException extends RuntimeException {

    private final double amount;

    public InsufficientFundsException(double amount) {
        super(String.format("Insufficient funds. Requested: %.2f", amount));
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}
