package com.example.demo.interfaces;

import com.example.demo.records.Car;
import com.example.demo.util.CarListDemo;

@FunctionalInterface
public interface CarFilter {

    boolean filter(Car car);

    // método extra default (Java 8+)
    default CarFilter and(CarFilter other) {
        return c -> this.filter(c) && other.filter(c);
    }
}
