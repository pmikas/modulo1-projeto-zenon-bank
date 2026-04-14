package br.com.zenon;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toSet;

public class FraudAnalyzer {

    public void fraudNumber(List<Transaction> data) {
        long value = data.stream().filter(d -> d.isFraud() == 1).count();
        System.out.println("1. Total de Fraudes: " + value);
    }

    public void maxAmount(List<Transaction> data) {
        System.out.println("2. Top 3 Fraudes de Maior valor:");
        List<BigDecimal> values = data.stream()
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .map(Transaction::amount)
                .limit(3)
                .toList();
        values.forEach(IO::println);
    }

    public void suspiciousCustomers(List<Transaction> data) {
        System.out.println("3. Clientes Suspeitos:");
        List<String> values = data.stream()
                .filter(d -> d.isFraud() == 1)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .map(t -> t.origin().name())
                .distinct()
                .limit(5)
                .toList();
//        System.out.println(data);
        values.forEach(IO::println);
    }

    public void totalLoss(List<Transaction> data) {
        BigDecimal values = data.stream().filter(d -> d.isFraud() == 1).map(Transaction::amount).reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("4. Prejuizo Total: " + values);
    }

    public void fraudType(List<Transaction> data) {
        Map<TransactionType, Long> values = data.stream()
                .filter(d -> d.isFraud() == 1)
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));
        System.out.println("5. Fraudes por Tipo:");
        values.forEach((type, count) -> IO.println("- %s: %d". formatted(type,count)));

    }
}
