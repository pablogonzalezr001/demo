package com.example.demo.streams.exercise01;

import com.example.demo.dto.Payment;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Payments {

    static Stream<String> duplicatedPaymentReferences(
            Stream<Payment> payments
    ) {

        Map<String, Long> paymentsDone = payments.collect(Collectors.groupingBy(
                Payment::reference,
                java.util.stream.Collectors.counting()
        ));

        return paymentsDone.entrySet().stream()
                .filter(entry -> entry.getValue() > 1 && !"CANCELLED".equals(entry.getKey()))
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
