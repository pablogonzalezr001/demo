package com.example.demo.streams.exercise03_f_interfaces;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

public class StreamFunctionalInterfaceList {

    // -----------------------------------------------------------
    // Implementa un método que reciba una lista de Function<T, T> y las ejecute en orden sobre un stream de entrada.
    // usando : <T> Stream<T> applyPipeline(
    //    Stream<T> input,
    //    List<Function<T, T>> steps
    //);
    // -----------------------------------------------------------

    public static <T> Stream<T> applyPipeline(
            Stream<T> input,
            List<Function<T, T>> steps
    ) {
        Stream<T> result = input;
        for (Function<T, T> step : steps) {
            //result = result.map(word-> step.apply(word));
            //result = result.map(step::apply);
            result = result.map(step);
        }
        return result;
    }

    public static <T> Stream<T> applyPipelineBest(
            Stream<T> input,
            List<Function<T, T>> steps
    ) {
        Function<T, T> pipeline = steps.stream()
                .reduce(Function.identity(), Function::andThen);

        return input.map(pipeline);
    }

    public static void main(String[] args) {
        Stream<String> input = Stream.of(
                "  hello  ",
                "  world  ",
                "  stream  "
        );

        List<Function<String, String>> steps = List.of(
                s -> s.trim(),
                s -> s.toUpperCase()
        );

        applyPipeline(input, steps).forEach(System.out::println);
        System.out.println("--- Using applyPipelineBest ---");
        input = Stream.of(
                "  hello  ",
                "  world  ",
                "  stream  "
        );
        applyPipelineBest(input, steps).forEach(System.out::println);
    }
}
