package br.com.zenon;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.Objects;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Path path = Paths.get("data","PS_20174392719_1491204439457_log.csv");
//        Path path = Paths.get("data","paysim_with_bad_data.csv");
        List<Transaction> data = TransactionIngestor.readFile(path);

        long errorCounter = data.stream().filter(Objects::isNull).count();
        System.out.println(errorCounter);

        data.removeAll(Collections.singleton(null));
//        data.forEach(IO::println);

        FraudAnalyzer fraudAnalyzer = new FraudAnalyzer();
        fraudAnalyzer.fraudNumber(data);
        fraudAnalyzer.maxAmount(data);
        fraudAnalyzer.suspiciousCustomers(data);
        fraudAnalyzer.totalLoss(data);
        fraudAnalyzer.fraudType(data);
    }
}
