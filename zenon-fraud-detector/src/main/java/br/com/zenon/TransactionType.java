package br.com.zenon;

import java.util.Arrays;

public enum TransactionType {
    CASH_IN, CASH_OUT, DEBIT, PAYMENT, TRANSFER;

    public static TransactionType fromString(String value) {
        for (TransactionType type : TransactionType.values()) {
            if (type.name().equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new ZenonException("No enum constant br.com.zenon.fraud.TranctionType." + value);
    }
}
