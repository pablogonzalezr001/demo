package com.example.demo.v_threads;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.StructuredTaskScope;
import java.util.function.Function;
import java.util.stream.Stream;

public class VirtualThreadPerTaskExe {

    public static void main(String[] args) {
        exampleMethod_wait();
        exampleMethod();
        exampleHttp_caller();
        System.out.println(exampleCache("key1"));
    }

    private static void exampleMethod_wait() {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor() ) {
            executor.submit(() -> {
                Thread.sleep(5000);
                System.out.println("Hello from virtual thread: " + Thread.currentThread().getName());
                return "Task Completed";
            });

        }
    }

    private static void exampleMethod() {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor() ) {
            for (int i = 0; i < 10; i++) {
                final int taskId = i;
                executor.submit(() -> {
                    System.out.println("Task " + taskId + " is running in thread: " + Thread.currentThread().getName());
                });
            }
        }
    }

    public static void exampleHttp_caller() {
        // Placeholder for HTTP caller example using virtual threads
        Stream<String> urls = Stream.of(
                "http://example.com/api/data1",
                "http://example.com/api/data2",
                "http://example.com/api/data3"
        );

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {

            List<Future<String>> urlsExecuted = urls.map(url -> executor.submit(() -> callApi(url)))
                    .toList();

            for (Future<String> future : urlsExecuted) {
                try {
                    String result = future.get();
                    System.out.println("API call result: " + result);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private static String callApi(String url) {
        System.out.println("Calling API at: " + url + " from thread: " + Thread.currentThread().getName());
        return url;
    }

    private static String exampleCache(String key){
        // Placeholder for cache example using virtual threads
        final Map<String, String> cache = new ConcurrentHashMap<>();
        Function<String, String> computeIfAbsent = s ->  "ComputedValueFor: " + s;
        return cache.computeIfAbsent(key, computeIfAbsent);
    }

    private void getConcurrencyFailed() {
        /*try(var scope = new StructuredTaskScope.ShutdownOnFailure()) {
            var a = scope.fork(this::serviceA);
            var b = scope.fork(this::serviceB);
            return a.get() + b.get();
        } catch (Exception e) {
            System.err.println("Concurrency failed: " + e.getMessage());
            return "Default Value due to failure";
        }*/
    }
}
