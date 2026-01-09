package com.example.demo.util.exercise02;

import com.example.demo.dto.PendingTransaction;
import com.example.demo.dto.ProcessedTransaction;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Transactions {

    static Stream<PendingTransaction> reconcileAdvanced(
            Stream<PendingTransaction> pending,
            Stream<Stream<ProcessedTransaction>> processed
    ){
        List<ProcessedTransaction> notProcessedList = processed
                .flatMap(processedStream -> processedStream)
                .filter(Objects::nonNull)
                .filter(processedTransaction ->
                        processedTransaction.status().isPresent() && !processedTransaction.status().get().equals("DONE"))
                .toList();

        return pending.filter(Objects::nonNull)
                .filter(notProcessedYet -> notProcessedYet.id() != null)
                .filter(pendingTransaction ->
                        notProcessedList.stream()
                                .filter( notProcessedItem -> notProcessedItem.id() != null)
                                .anyMatch(notProcessedListItem ->
                                pendingTransaction.id().equals(notProcessedListItem.id())
                        ));

    }

    public static void main(String[] args) {

        Stream<PendingTransaction> pending = Stream.of(
                new PendingTransaction("tx1"),
                new PendingTransaction("tx2"),
                new PendingTransaction("tx3"),
                new PendingTransaction("tx4")
        );

        Stream<Stream<ProcessedTransaction>> processed = Stream.of(
                Stream.of(
                        new ProcessedTransaction("tx1", java.util.Optional.of("DONE")),
                        new ProcessedTransaction("tx2", java.util.Optional.of("PENDING"))
                ),
                Stream.of(
                        new ProcessedTransaction("tx3", java.util.Optional.of("FAILED")),
                        new ProcessedTransaction("tx4", java.util.Optional.of("DONE"))
                )
        );

        Stream<PendingTransaction> result = reconcileAdvanced(pending, processed);
        result.forEach(e -> System.out.println("Pending Transaction ID: " + e.id()));

    }
}
