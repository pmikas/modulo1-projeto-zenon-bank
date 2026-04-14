package br.com.zenon;

import java.math.BigDecimal;
import java.util.Arrays;

public record Transaction(Integer step, TransactionType type, BigDecimal amount, TransactionCustomer origin,
                          TransactionCustomer receipt, Integer isFraud, Integer isFlaggedFraud) {

    public Transaction {
        if (step <= 0) {
            throw new ZenonException("step should be positive: " + step);
        }

        if (amount.signum() < 0) {
            throw new ZenonException("amount should be positive: " + amount);
        }
    }
}
