package com.example.demo.streams;

import java.util.List;

public class CarListDemo  {

    public static record CarOne(String type, String model, String make, double engineCapacity) {
        @Override
        public String toString() {
            return String.format("CarOne[type=%s, model=%s, make=%s, engineCapacity=%.1fL]",
                    type, model, make, engineCapacity);
        }
    }

    public static void main(String[] args) {
        List<CarOne> CarOnes = List.of(
                new CarOne("Sedan",      "Corolla",        "Toyota",     1.8),
                new CarOne("Hatchback",  "Civic",          "Honda",      2.0),
                new CarOne("SUV",        "RAV4",           "Toyota",     2.5),
                new CarOne("Sedan",      "Model S",        "Tesla",      0.0),   // eléctrico -> 0.0L
                new CarOne("SUV",        "CX-5",           "Mazda",      2.5),
                new CarOne("Coupe",      "Mustang",        "Ford",       5.0),
                new CarOne("Hatchback",  "Golf",           "Volkswagen", 1.4),
                new CarOne("Sedan",      "Accord",         "Honda",      1.5),
                new CarOne("Pickup",     "F-150",          "Ford",       3.5),
                new CarOne("SUV",        "Highlander",     "Toyota",     3.5),
                new CarOne("Sedan",      "A4",             "Audi",       2.0),
                new CarOne("Hatchback",  "i30",            "Hyundai",    1.6),
                new CarOne("SUV",        "Tucson",         "Hyundai",    2.0),
                new CarOne("Sedan",      "Camry",          "Toyota",     2.5),
                new CarOne("Coupe",      "BRZ",            "Subaru",     2.0),
                new CarOne("Hatchback",  "Polo",           "Volkswagen", 1.0),
                new CarOne("Compact",    "Fiesta",         "Ford",       1.0),
                new CarOne("SUV",        "Escape",         "Ford",       2.0),
                new CarOne("Electric",   "Leaf",           "Nissan",     0.0),
                new CarOne("MPV",        "Sienna",         "Toyota",     3.5)
        );

        // Imprimir la lista
        CarOnes.forEach(System.out::println);
    }
}
