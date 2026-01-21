package com.example.demo.streams.exercise03_f_interfaces;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class PredicateComposition {

    // TODO Exercise 3: Predicate Composition
    //  1. Recibes múltiples validadores (Predicate<T>).:
    //  2. Devuelve los elementos que cumplen todos los validadores

    static <T> Stream<T> validateAll(
            Stream<T> input,
            List<Predicate<T>> validators
    ){
        Predicate<T> combinedValidator = validators.stream()
                .reduce(t -> true, Predicate::and); // short-circuit , allMatch es short-circuit

        return input.filter(combinedValidator);
    }

    static <T> Stream<T> validateAllOptimized(
            Stream<T> input,
            List<Predicate<T>> validators
    ){
        return input.filter(item -> {
            for (Predicate<T> validator : validators) {
                if (!validator.test(item)) {
                    return false; // ⛔ short-circuit inmediato
                }
            }
            return true;
        });
    }

    static <T> Stream<T> validateAllClean(
            Stream<T> input,
            List<Predicate<T>> validators
    ){
        Predicate<T> combined = validators.stream()
                .reduce(Predicate::and)
                .orElse(t -> true);

        return input.filter(combined);
    }

    public static void main(String[] args) {

        Stream<String> input = Stream.of(
                "apple",
                "banana",
                "avocado",
                "grape",
                "apricot"
        );

        List<Predicate<String>> validators = List.of(
                s -> s.startsWith("a"),
                s -> s.length() > 5
        );

        validateAll(input, validators)
                .forEach(System.out::println);

        System.out.println("--- Using validateAllOptimized ---");
        input = Stream.of(
                "apple",
                "banana",
                "avocado",
                "grape",
                "apricot"
        );


        validateAllOptimized(input, validators)
                .forEach(System.out::println);

        System.out.println("--- Using validateAllClean ---");
        input = Stream.of(
                "apple",
                "banana",
                "avocado",
                "grape",
                "apricot"
        );

        validateAllClean(input, validators)
                .forEach(System.out::println);
    }
}



