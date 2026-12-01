package br.com.zenon.fraud;

import java.util.*;

public class TransactionMapRepository implements TransactionRepository {

    private final Map<String, Transaction> transactions = new HashMap<>();

    public TransactionMapRepository(final List<Transaction> transactions) {
        transactions.forEach(t->this.transactions.putIfAbsent(t.origin().name(), t));
    }

    @Override
    public Optional<Transaction> buscarClienteDeOrigem(String customerName){
        return Optional.ofNullable(transactions.get(customerName));
    }

}
