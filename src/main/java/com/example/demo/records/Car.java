package com.example.demo.records;

public record Car(String type, String model, String make, double engineCapacity) {
    @Override
    public String toString() {
        return String.format("Car[type=%s, model=%s, make=%s, engineCapacity=%.1fL]",
                type, model, make, engineCapacity);
    }
}
