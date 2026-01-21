package com.example.demo.streams.exercise01;

import com.example.demo.dto.Product;
import com.example.demo.dto.StockConfirmation;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class ProductsOrders {

    private static Stream<Product> productsWithoutStock(
            Stream<Product> products,
            Stream<StockConfirmation> confirmations
    ) {

        List<StockConfirmation> stockConfirmations = confirmations.toList();

        products = products.filter(product ->
                stockConfirmations
                        .stream().filter(Objects::nonNull)
                        .filter(confirmation -> confirmation.quantity() != null && confirmation.quantity() > 0)
                        .noneMatch(confirmation ->
                                confirmation.productId()
                                        .equals(product.productId())
                        )
        );

        return products;
    }

    public static void main(String[] args) {

        Stream<Product> products = Stream.of(
                new Product("prod1"),
                new Product("prod2"),
                new Product("prod3")
        );

        Stream<StockConfirmation> confirmations = Stream.of(
                new StockConfirmation("prod1", 10),
                new StockConfirmation("prod3", 5)
        );

        productsWithoutStock(products, confirmations)
                .forEach(product -> System.out.println("Product without stock confirmation: " + product.productId()));
    }
}
