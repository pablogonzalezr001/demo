package com.example.demo.streams.exercise01;

import java.util.List;
import java.util.function.Predicate;

public class WithPredicateList {

    public static int totalValues(List<Integer> numbers, Predicate<Integer> selector) {
        int result = 0;
        for(var value: numbers){
            if(selector.test(value)){
                result +=value;
            }
        }

        for (Integer number : numbers) {
            boolean allMatch = true;
        }
        return result;
    }

    public static boolean isMultipleOfCero(Predicate<Integer> predicate, Integer number) {
        return predicate.test(number);
    }

    public static boolean predicateList(List<Predicate<Integer>> predicates, Integer value) {
        for (Predicate<Integer> predicate : predicates) {
            if (!predicate.test(value)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("Hello, World!");
        var list = java.util.List.of(
                (java.util.function.Predicate<String>) s -> s.length() > 3,
                s -> s.contains("a"),
                s -> s.startsWith("J")
        );



        var list1 = List.of(12, 7, 25, 42, 3, 88, 101, 56);
        System.out.println("totalValues:"+totalValues(list1, e -> true));


        for(var value: list1){
            System.out.println("isMultipleOfCero:"+ isMultipleOfCero(e -> e % 2 == 0, value));
        }

        var listNumber = java.util.List.of(
                (java.util.function.Predicate<Integer>) n -> n > 10,
                n -> n % 2 == 0,
                n -> n < 100
        );

        for(var value: list1) {
            System.out.println("predicateList:" +predicateList(listNumber, value));
        }

    }


}
