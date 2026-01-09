package com.example.demo.util.exercise03_f_interfaces;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ReusableFunctionalAggregation {

    // TOTO Exercise 3: Implementa un método genérico que agrupa y reduce usando funciones inyectadas.

    static <T, K, R> Map<K, R> groupAndReduce(
            Stream<T> input,
            Function<T, K> classifier,
            BinaryOperator<R> reducer,
            Function<T, R> mapper
    ){

        return input.collect(
                Collectors.groupingBy(
                        classifier,
                        Collectors.mapping(
                                mapper,
                                Collectors.reducing(reducer)
                        )
                )
        ).entrySet().stream()
                .filter(e -> e.getValue().isPresent())
                .collect(
                        Collectors.toMap(
                                Map.Entry::getKey,
                                e -> e.getValue().get()
                        )
                );

    }

    public static void main(String[] args) {

        Stream<String> input = Stream.of(
                "apple",
                "apricot",
                "banana",
                "blueberry",
                "avocado",
                "blackberry"
        );

        Function<String, String> classifier = s -> s.substring(0, 1); // first letter
        BinaryOperator<Integer> reducer = Integer::max; // max length
        Function<String, Integer> mapper = String::length; // length of the string

        groupAndReduce(input, classifier, reducer, mapper)
                .forEach((k, v) -> System.out.println(k + " -> " + v));

    }
}
