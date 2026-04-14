package br.com.zenon;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static br.com.zenon.TransactionType.CASH_OUT;
import static br.com.zenon.TransactionType.PAYMENT;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Path path = Paths.get("data","PS_20174392719_1491204439457_log.csv");

        List<Transaction> data = TransactionIngestor.readFile(path);

        data.forEach(IO::println);

    }
}
