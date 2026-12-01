package br.com.zenon;

import br.com.zenon.fraud.*;
import java.util.List;
import java.util.Optional;

public class Main {
    static void main() throws RuntimeException {
        final String caminho = "../data/PS_20174392719_1491204439457_log.csv";
        final List<Transaction> transactionList = new TransactionIngestor(caminho).getTransactions();
//        final FraudAnalyzer fraudAnalyzer = new FraudAnalyzer(transactionList);
        final TransactionListRepository listRepository = new TransactionListRepository(transactionList);
        final TransactionMapRepository mapRepository = new TransactionMapRepository(transactionList);

        buscar(listRepository,"C12345");
        buscar(listRepository,"C1231006815");
        buscar(listRepository,"C1868032458");
        buscar(mapRepository,"C1868032458");
        buscar(mapRepository,"C12345");


//        System.out.println("1. Total de Fraudes: " + fraudAnalyzer.getTotalFraudes());
//        System.out.println("2. Top 3 Fraudes de Maior Valor:");
//        fraudAnalyzer.getFraudesPorValor().stream().limit(3).map(BigDecimal::toPlainString).forEach(System.out::println);
//        System.out.println("3. Clientes Suspeitos:");
//        fraudAnalyzer.getClientesComMaisFraudes().stream().limit(5).forEach(System.out::println);
//
//        System.out.println("4. Prejuízo Total: " + fraudAnalyzer.getValorTotalEmFraudes());
//        System.out.println("5. Fraudes por Tipo:");
//        fraudAnalyzer.getTipoDeTransacaoComFraudes().forEach((k,v) -> System.out.println(" - " + k + ": " + v));

    }

    private static void buscar(TransactionRepository repository, String nome) {
        final long init = System.nanoTime();
        final Optional<Transaction> transaction = repository.buscarClienteDeOrigem(nome);
        final long fim = System.nanoTime();

        transaction.ifPresentOrElse(
                t -> System.out.println("Busca levou "+(fim-init)+" -> "+ t),
                () -> System.out.println("Busca levou "+(fim-init)+" -> Transação não encontrada para o cliente " + nome )
        );
    }

}
