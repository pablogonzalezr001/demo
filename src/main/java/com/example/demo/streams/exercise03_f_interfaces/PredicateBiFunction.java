package com.example.demo.streams.exercise03_f_interfaces;

import java.util.function.BiFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class PredicateBiFunction {

    // -----------------------------------------------------------
    // Aplica una transformación solo si se cumple una condición, usando Predicate + BiFunction.
    // Implementa el método:
    // <T, R> Stream<R> conditionalMap(
    //    Stream<T> input,
    //    Predicate<T> condition,
    //    BiFunction<T, Boolean, R> mapper
    // );
    // -----------------------------------------------------------

    public static <T, R> Stream<R> conditionalMap(
            Stream<T> input,
            Predicate<T> condition,
            BiFunction<T, Boolean, R> mapper
    ) {
        return input.map(item -> mapper.apply(item, condition.test(item)));
    }


    public static void main(String[] args) {

        Stream<String> input = Stream.of(
                "apple",
                "banana",
                "avocado",
                "grape",
                "apricot"
        );

        Predicate<String> condition = s -> s.startsWith("a");

        BiFunction<String, Boolean, String> mapper = (s, cond) -> {
            if (cond) {
                return s.toUpperCase();
            } else {
                return s.toLowerCase();
            }
        };

        conditionalMap(input, condition, mapper)
                .forEach(System.out::println);
    }

}
