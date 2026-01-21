package com.example.demo.streams;

import java.util.*;
import java.util.stream.Stream;

public class Reconciler {

    // -----------------------------------------------------------
    // 1. You are working with transaction system and your goal is filter Stream<PendingTransaction>
    // to retrieve only transactions that have already been processed.You have written a Reconciler class that has
    // a reconcile method which returns a Stream<PendingTransaction> and accepts two arguments:
    //  Stream<PendingTransaction>
    //  Stream<Stream<ProcessedTransaction>>
    // Both arguments can be null, empty or non-empty. Whatever the values for the argument are, you must´n return null. Always return a empty or filtered Stream.
    // We have already told the developers responsible for processing transactions
    //that it's pointless to wrap a Stream in another Stream, In response,
    //they have told us that this is to be fixed, but no earlier than in version 2.
    //Also, they have warned us that the wrapped Stram may be null , and it may  also contains null values.
    //A PendingTransaction is considered processed If:
    // a corresponding object is found in Stream<Stream<ProcessedTransaction>>
    // the corresponding object has the same ID, but the type of PendingTransaction.id is String and might be null or empty .  or empty. Luckily, if it has a value, it will certainly be a numeric value.
    // the ProcessedTransaction.status , wich has type Optional<String> , has a value equal DONE, , which is case((-))insensitive. This field might be null, too
    // the value of PendingTransaction.id field is always set correctly .
    // To access PendingTransaction.id or ProcessedTransaction.id fields , call getId().
    // To access ProcessedTransaction.status, call ProcessedTransaction.getStatus().
    // -----------------------------------------------------------
    public Stream<PendingTransaction> reconcile(
            Stream<PendingTransaction> pendingTransactions,
            Stream<Stream<ProcessedTransaction>> processedTransactions) {

        // Obligatorio según tests
        if (pendingTransactions == null) {
            return Stream.empty();
        }

        Set<String> processedIds = new HashSet<>();

        if (processedTransactions != null) {
            processedTransactions
                    .filter(Objects::nonNull)
                    .forEach(inner ->
                            inner.filter(Objects::nonNull)
                                    .forEach(pt -> {
                                        if (pt.getId() != null &&
                                                !pt.getId().isEmpty() &&
                                                pt.getStatus() != null &&
                                                pt.getStatus().isPresent() &&
                                                !pt.getStatus().get().isEmpty() &&
                                                "DONE".equalsIgnoreCase(pt.getStatus().get())) {

                                            processedIds.add(pt.getId());
                                        }
                                    })
                    );
        }

        return pendingTransactions
                .filter(Objects::nonNull)
                .filter(pt -> pt.getId() != null && !pt.getId().isEmpty())
                .filter(pt -> !processedIds.contains(pt.getId()));
    }

    static class ProcessedTransaction {
        private String id;
        private Optional<String> status;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public Optional<String> getStatus() {
            return status;
        }

        public void setStatus(Optional<String> status) {
            this.status = status;
        }
    }

    static class PendingTransaction {
        private String id;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }
    }

    public static void main(String[] args) {
        Reconciler reconciler = new Reconciler();

        // Create sample pending transactions
        PendingTransaction pt1 = new PendingTransaction();
        pt1.setId("1001");
        PendingTransaction pt2 = new PendingTransaction();
        pt2.setId("1002");
        PendingTransaction pt3 = new PendingTransaction();
        pt3.setId("1003");

        List<PendingTransaction> pendingList = Arrays.asList(pt1, pt2, pt3);

        // Create sample processed transactions
        ProcessedTransaction pr1 = new ProcessedTransaction();
        pr1.setId("1001");
        pr1.setStatus(Optional.of("DONE"));
        ProcessedTransaction pr2 = new ProcessedTransaction();
        pr2.setId("1002");
        pr2.setStatus(Optional.of("PENDING"));

        List<ProcessedTransaction> processedInnerList = Arrays.asList(pr1, pr2);
        List<Stream<ProcessedTransaction>> processedOuterList = Arrays.asList(processedInnerList.stream());

        // Call reconcile
        Stream<PendingTransaction> result = reconciler.reconcile(
                pendingList.stream(),
                processedOuterList.stream()
        );

        // Print filtered IDs
        result.forEach(pt -> System.out.println("Processed: " + pt.getId()));

    }

}
