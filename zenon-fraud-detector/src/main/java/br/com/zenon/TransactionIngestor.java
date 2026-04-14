package br.com.zenon;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class TransactionIngestor {

    public static List<Transaction> readFile(Path path) {
        int rowsNumber = 10;
        List<Transaction> transactionData = new ArrayList<>();

        try (Stream<String> rows = Files.lines(path)) {
            rows.skip(1)
                    .map(row -> row.split(","))
                    .limit(rowsNumber)
                    .forEach(row -> transactionData.add(new Transaction(
                            Integer.parseInt(row[0]), TransactionType.valueOf(row[1]), new BigDecimal(row[2]),
                            new TransactionCustomer(row[3], new BigDecimal(row[4]), new BigDecimal(row[5])),
                            new TransactionCustomer(row[6], new BigDecimal(row[7]), new BigDecimal(row[8])),
                            Integer.parseInt(row[9]), Integer.parseInt(row[10])
                            )));
            return transactionData;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
