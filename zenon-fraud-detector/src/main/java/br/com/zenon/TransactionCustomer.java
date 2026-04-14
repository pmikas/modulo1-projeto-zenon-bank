package br.com.zenon;

import java.math.BigDecimal;
import java.util.Objects;

public record TransactionCustomer(String name, BigDecimal newBalance, BigDecimal oldBalance) {

    public TransactionCustomer {
        Objects.requireNonNull(name);
        Objects.requireNonNull(newBalance);
        Objects.requireNonNull(oldBalance);

        if (Objects.equals(name, "")){
            throw new ZenonException("name should not be empty");
        }

        if (newBalance.signum() < 0) {
            throw new ZenonException("newBalance should be positive: " + newBalance);
        }

        if (oldBalance.signum() < 0) {
            throw new ZenonException("oldBalance should be positive: " + oldBalance);
        }
    }
}
