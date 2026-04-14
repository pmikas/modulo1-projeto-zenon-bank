package br.com.zenon;

import java.math.BigDecimal;

public record Transaction(Integer step, TransactionType type, BigDecimal amount, TransactionCustomer origin,
                          TransactionCustomer receipt, Integer isFraud, Integer isFlaggedFraud) {
}
