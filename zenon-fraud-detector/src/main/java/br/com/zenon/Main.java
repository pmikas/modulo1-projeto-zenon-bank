package br.com.zenon;

import java.math.BigDecimal;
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
        List<Transaction> data = new ArrayList<>();

        data.add(new Transaction(1, PAYMENT, new BigDecimal("9839.64"), new TransactionCustomer("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36")), new TransactionCustomer("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0")),0,0));
        data.add(new Transaction(743, CASH_OUT, new BigDecimal("850002.52"), new TransactionCustomer("C1280323807",new BigDecimal("85002.52"), new BigDecimal("0.0")), new TransactionCustomer("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63")),1,0));

        data.forEach(IO::println);


    }
}
