package br.com.zenon.fraud;

import java.util.List;
import java.util.Optional;


public class TransactionListRepository implements TransactionRepository {

    private final List<Transaction> transactions;

    public TransactionListRepository(final List<Transaction> transactions) {
        this.transactions = transactions;
    }

    @Override
    public Optional<Transaction> buscarClienteDeOrigem(String customerName){
        return transactions.stream()
                .filter(t -> t.origin().name().equals(customerName))
                .findFirst();
    }

}
