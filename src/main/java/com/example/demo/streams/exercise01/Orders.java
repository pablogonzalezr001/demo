package com.example.demo.streams.exercise01;

import com.example.demo.dto.PendingOrder;
import com.example.demo.dto.ProcessedOrder;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class Orders {
    static Set<String> pendingStatuses = Set.of("FAILED", "PENDING", "IN_PROGRESS");
    static Set<String> allowedStatuses = Set.of("COMPLETED", "PENDING");


    static List<String> allStatuses = List.of(
            "COMPLETED",
            "PENDING",
            "FAILED",
            "IN_PROGRESS"
    );

    private static boolean validaStatus(List<Predicate<ProcessedOrder>> validations,
                                        ProcessedOrder processedOrder) {
        Predicate<ProcessedOrder> r =  validations.
                stream().
                reduce(t -> true, Predicate::and);

        return r.test(processedOrder);
    }

    public static Stream<PendingOrder> getPendingOrders(Stream<PendingOrder> pendingOrders,
                                                        Stream<ProcessedOrder> processedOrders) {
        List<Predicate<ProcessedOrder>> predicates = List.of(s -> s.getStatus().isPresent()
        , s ->  pendingStatuses.contains(s.getStatus().orElse("COMPLETED"))
        );

        List<ProcessedOrder> noCompletedOrders = processedOrders
                .filter(Objects::nonNull)
                .filter(order -> validaStatus(predicates, order))
                //.filter(order -> order.getStatus().isPresent() && pendingStatuses.contains(order.getStatus().get()))
                //.filter(order -> order.getStatus().isPresent() && !order.getStatus().get().equals("COMPLETED"))
                .toList();

        return pendingOrders.filter(Objects::nonNull)
                .filter(e -> noCompletedOrders.stream().anyMatch(ord -> e.getId().equals(ord.getId())));

    }

    public static void main(String[] args) {
        System.out.println("Orders class");

        Stream<PendingOrder> pendingOrders = Stream.of(
                createPendingOrder("1"),
                createPendingOrder("2"),
                createPendingOrder("3"),
                createPendingOrder("4")
        );

        Stream<ProcessedOrder> processedOrders = Stream.of(
                createProcessedOrder("1", "COMPLETED"),
                createProcessedOrder("2", "PENDING"),
                createProcessedOrder("3", "IN_PROGRESS"),
                createProcessedOrder("4", "FAILED")
        );

        Stream<PendingOrder> result = getPendingOrders(pendingOrders, processedOrders);
        result.forEach(e -> System.out.println("Pending Order ID: " + e.getId()));

    }

    private static ProcessedOrder createProcessedOrder(String id, String completed) {
        ProcessedOrder processedOrder = new ProcessedOrder();
        processedOrder.setId(id);
        processedOrder.setStatus(completed != null ? java.util.Optional.of(completed) : java.util.Optional.empty());
        return processedOrder;
    }

    private static PendingOrder createPendingOrder(String id) {
        PendingOrder pendingOrder = new PendingOrder();
        pendingOrder.setId(id);
        return pendingOrder;
    }
}
