package com.example.demo.streams.exercise02;

import com.example.demo.dto.Product;
import com.example.demo.dto.Stock;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class OutOfStockConfirmed {


    static Stream<Product> productsWithoutStock(
            Stream<Product> products,
            Stream<Stock> stocks
    ){
        Set<String> outOfStockProductIds = stocks
                .filter(stock -> stock.quantity() <= 0  )
                .map(Stock::productId)
                .collect(Collectors.toSet());

        return products
                .filter(product -> outOfStockProductIds.contains(product.productId()));
    }

    public static void main(String[] args) {
        System.out.println("OutOfStockConfirmed");

        Stream<Product> products = Stream.of(
                new Product("prod1"),
                new Product("prod2"),
                new Product("prod3"),
                new Product("prod4")
        );

        Stream<Stock> stocks = Stream.of(
                new Stock("prod1", 0),
                new Stock("prod2", 5),
                new Stock("prod3", -2),
                new Stock("prod4", 10)
        );

        productsWithoutStock(products, stocks)
                .forEach(product -> System.out.println("Product without stock: " + product.productId()));

    }
}
