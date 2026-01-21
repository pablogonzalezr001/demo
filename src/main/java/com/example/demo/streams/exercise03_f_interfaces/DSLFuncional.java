package com.example.demo.streams.exercise03_f_interfaces;

import java.util.List;
import java.util.function.Predicate;

public class DSLFuncional {

    // TODO Exercise 4: Construye un filtro dinámico combinando Predicate<T> basado en reglas.

    static  <T> Predicate<T> buildFilter(List<Predicate<T>> rules) {
        return rules.stream()
                .reduce(Predicate::and)
                .orElse(t -> true);
    }

    public static void main(String[] args) {

        List<Predicate<String>> rules = List.of(
                s -> s.startsWith("a"),
                s -> s.length() > 5
        );

        Predicate<String> filter = buildFilter(rules);

        System.out.println(filter.test("avocado")); // true
        System.out.println(filter.test("apple"));   // false
        System.out.println(filter.test("banana"));  // false
    }
}
