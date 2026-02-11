package com.example.demo.streams.exercise01;

import com.example.demo.dto.Payment;

import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Payments {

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

    public static void main(String[] args) {
        System.out.println("Payments class executed.");
        Stream<Payment> payments = Stream.of(
                new Payment("REF123", "COMPLETED"),
                new Payment("REF456", "PENDING"),
                new Payment("REF123", "COMPLETED"),
                new Payment("REF789", "CANCELLED"),
                new Payment("REF456", "COMPLETED")
        );

        duplicatedPaymentReferences(payments).forEach(System.out::println);
    }
}
