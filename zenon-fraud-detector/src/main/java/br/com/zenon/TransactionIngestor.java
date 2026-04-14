package br.com.zenon;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class TransactionIngestor {

    public static List<Transaction> readFile(Path path) {
        int rowNumber = 50000;
        List<Transaction> transactionData = new ArrayList<>();

        try (Stream<String> rows = Files.lines(path)) {
            rows.skip(1)
                    .limit(rowNumber)
                    .map(row -> row.split(","))
                    .forEach(row -> transactionData.add(validateData(row)));
            return transactionData;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public static Transaction validateData(String[] row){
        try {
            if (Arrays.asList(row[2], row[4], row[5], row[7], row[8]).contains("")) {
                throw new ZenonException("must be not null");
            }
            return new Transaction(
                    Integer.parseInt(row[0]), TransactionType.fromString(row[1]), new BigDecimal(row[2]),
                    new TransactionCustomer(row[3], new BigDecimal(row[4]), new BigDecimal(row[5])),
                    new TransactionCustomer(row[6], new BigDecimal(row[7]), new BigDecimal(row[8])),
                    Integer.parseInt(row[9]), Integer.parseInt(row[10]));
        } catch (ZenonException e) {
            System.err.println("Erro: " + Arrays.toString(row) + " | " + e.getMessage());
        }
        return null;
    }
}
