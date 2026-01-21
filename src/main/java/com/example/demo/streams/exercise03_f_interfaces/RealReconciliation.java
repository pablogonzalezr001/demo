package com.example.demo.streams.exercise03_f_interfaces;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class RealReconciliation {

    // TODO Exercise 5: Enunciado
    //
    //Diseña una reconciliación donde:
    //
    //las reglas se inyectan como funciones
    //
    //la lógica NO está hardcodeada
    //
    //el pipeline es reusable

    static <T, U> Stream<T> reconcile(
            Stream<T> source,
            Stream<U> reference,
            Function<T, String> sourceKey,
            Function<U, String> refKey,
            Predicate<U> validRef

    ){
        // Implementación pendiente
        return source.filter(s ->
                reference
                        .filter(validRef)
                        .map(refKey)
                        .anyMatch(rk -> rk.equals(sourceKey.apply(s)))
        );
    }

    public static void main(String[] args) {
        // Ejemplo de uso pendiente

        Stream<String> source = Stream.of(
                "item1",
                "item2",
                "item3"
        );
        Stream<String> reference = Stream.of(
                "item1",
                "item2",
                "item3"
        );
        Function<String, String> sourceKey = s -> s;
        Function<String, String> refKey = s -> s;
        Predicate<String> validRef = s -> true;
        reconcile(source, reference, sourceKey, refKey, validRef)
                .forEach(System.out::println);
    }
}
