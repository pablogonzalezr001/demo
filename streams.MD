static Stream<String> usersWithValidEvents(
Stream<Event> events
){
return events
.filter(event -> "SUCCESS".equals(event.type()))
.map(Event::userId);
}

List<List<Session>> sessionsList = sessions
.map(s -> s.filter(Objects::nonNull).toList())
.toList();

        return users.filter(user ->
                sessionsList.stream()
                        .flatMap(List::stream)
                        .filter(session -> !session.valid())
                        .anyMatch(session -> session.userId().equals(user.id())));



private static boolean validaStatus(List<Predicate<ProcessedOrder>> validations,
ProcessedOrder processedOrder) {
Predicate<ProcessedOrder> r =  validations.
stream().
reduce(t -> true, Predicate::and);

        return r.test(processedOrder);
    }



private static Boolean isActive(List<Predicate<String>> validations, Payment payment) {
Predicate<String> result = validations.stream().reduce(r -> true, Predicate::and);

        return result.test(payment.status());
    }

    static Stream<String> duplicatedPaymentReferences(
            Stream<Payment> payments
    ) {

        List<Predicate<String>> validations = List.of( value -> !"CANCELLED".equals(value));

        Map<String, Long> paymentsDone = payments
                //.filter(p -> !"CANCELLED".equals(p.status()))
                .filter(payment -> isActive(validations, payment))
                .toList()
                .stream()
                .collect(Collectors.groupingBy(
                Payment::reference,
                java.util.stream.Collectors.counting()
        ));

        return paymentsDone.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .toList()
                .stream()
                .map(Map.Entry::getKey);

    }




List<StockConfirmation> stockConfirmations = confirmations.toList();

        products = products.filter(product ->
                stockConfirmations
                        .stream().filter(Objects::nonNull)
                        .filter(confirmation -> confirmation.quantity() != null && confirmation.quantity() > 0)
                        .noneMatch(confirmation ->
                                confirmation.productId()
                                        .equals(product.productId())
                        )
        );




List<List<Session>> sessionsList = sessions
.map(s -> s.filter(Objects::nonNull).toList())
.toList();

        return users.filter(user ->
                sessionsList.stream()
                        .flatMap(List::stream)
                        .filter(session -> !session.valid())
                        .anyMatch(session -> session.userId().equals(user.id())));




static Stream<Product> productsWithoutStock(
Stream<Product> products,
Stream<Stock> stocks
){
Set<String> outOfStockProductIds = stocks
.filter(stock -> stock.quantity() <= 0  )
.map(Stock::productId)
.collect(Collectors.toSet());

        return products
                .filter(product -> outOfStockProductIds.contains(product.productId()));
    }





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


Stream<String> urls = Stream.of(
"http://example.com/api/data1",
"http://example.com/api/data2",
"http://example.com/api/data3"
);

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {

            List<Future<String>> urlsExecuted = urls.map(url -> executor.submit(() -> callApi(url)))
                    .toList();
}


