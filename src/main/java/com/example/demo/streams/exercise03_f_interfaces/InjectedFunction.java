package com.example.demo.streams.exercise03_f_interfaces;

import java.util.function.Function;
import java.util.stream.Stream;

public class InjectedFunction {

    // TODO Exercise 1: Cada elemento puede generar 0..N resultados según una función inyectada.

    static <T, R> Stream<R> dynamicFlatMap(
            Stream<T> input,
            Function<T, Stream<R>> expander
    ) {
        return input.flatMap(expander);
    }

    public static void main(String[] args) {

        Stream<String> input = Stream.of(
                "apple",
                "banana",
                "avocado",
                "grape",
                "apricot"
        );

        Function<String, Stream<String>> expander = s -> {
            if (s.startsWith("a")) {
                return Stream.of(s, s.toUpperCase(), s);
            } else {
                return Stream.empty();
            }
        };

        dynamicFlatMap(input, expander)
                .forEach(System.out::println);
    }
}
