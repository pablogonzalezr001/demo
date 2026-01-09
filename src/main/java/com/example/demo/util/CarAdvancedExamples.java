package com.example.demo.util;

import com.example.demo.interfaces.CarFilter;
import com.example.demo.records.Car;
import java.util.*;

import java.util.function.*;
import java.util.stream.Collectors;


public class CarAdvancedExamples {

        // ------------------------------


            public static void main(String[] args) {
                // LISTA BASE DE 20 AUTOS
                List<Car> cars = List.of(
                    new Car("Sedan", "Corolla", "Toyota", 1.8),
                    new Car("Hatchback", "Civic", "Honda", 2.0),
                    new Car("SUV", "RAV4", "Toyota", 2.5),
                    new Car("Sedan", "Model S", "Tesla", 0.0),
                    new Car("SUV", "CX-5", "Mazda", 2.5),
                    new Car("Coupe", "Mustang", "Ford", 5.0),
                    new Car("Hatchback", "Golf", "Volkswagen", 1.4),
                    new Car("Sedan", "Accord", "Honda", 1.5),
                    new Car("Pickup", "F-150", "Ford", 3.5),
                    new Car("SUV", "Highlander", "Toyota", 3.5),
                    new Car("Sedan", "A4", "Audi", 2.0),
                    new Car("Hatchback", "i30", "Hyundai", 1.6),
                    new Car("SUV", "Tucson", "Hyundai", 2.0),
                    new Car("Sedan", "Camry", "Toyota", 2.5),
                    new Car("Coupe", "BRZ", "Subaru", 2.0),
                    new Car("Hatchback", "Polo", "Volkswagen", 1.0),
                    new Car("Compact", "Fiesta", "Ford", 1.0),
                    new Car("SUV", "Escape", "Ford", 2.0),
                    new Car("Electric", "Leaf", "Nissan", 0.0),
                    new Car("MPV", "Sienna", "Toyota", 3.5)
                );

                // -----------------------------------------------------------
                // 1. STREAM: Filtrar autos con capacidad > 2.0
                // ---
                List<Car> toyotaCars = cars.stream()
                        .filter(car -> car.engineCapacity() >= 2.0 && car.make().equals("Toyota"))
                        .toList();

                System.out.println("Toyota cars with engine capacity >= 2.0L:");
                toyotaCars.forEach(System.out::println);

                // -----------------------------------------------------------
                // 2. STREAM + MAP: Convertir a solo modelos
                // -----------------------------------------------------------
                System.out.println("\n--- STREAM + MAP: List of car models ---");
                List<String> carsMap = cars.stream()
                        .map(Car::model).toList();
                System.out.println("\nList of car models:");
                carsMap.forEach(System.out::println);

                // -----------------------------------------------------------
                // 3. STREAM + SET: Obtener marcas únicas
                // -----------------------------------------------------------
                System.out.println("\n--- STREAM + SET: Unique car makes ---");
                Set<String> carMakes = cars.stream()
                        .map(Car::make)
                        .collect(Collectors.toSet());
                System.out.println("\nUnique car makes:");
                carMakes.forEach(System.out::println);


                // -----------------------------------------------------------
                // 4. AGRUPAR: Map<String, List<Car>> agrupado por marca
                // -----------------------------------------------------------
                System.out.println("\n--- GROUP BY: Cars grouped by make ---");
                Map<String, List<Car>> carsByMake = cars.stream()
                        .collect(Collectors.groupingBy(Car::make));
                System.out.println("\nCars grouped by make:");
                carsByMake.forEach((make, carList) -> {
                    System.out.println("Make: " + make);
                    carList.forEach(System.out::println);
                });


                // -----------------------------------------------------------
                // 5. CONTAR: Map<String, Long> cantidad por tipo
                // -----------------------------------------------------------
                System.out.println("\n--- COUNT: Number of cars by type ---");
                Map<String, Long> carCountByType = cars.stream()
                        .collect(Collectors.groupingBy(Car::type, Collectors.counting()));
                System.out.println("\nNumber of cars by type:");
                carCountByType.forEach((type, count) ->
                    System.out.println("Type: " + type + ", Count: " + count)
                );


                // -----------------------------------------------------------
                // 6. MAX / MIN: Auto con motor más grande
                // -----------------------------------------------------------
                System.out.println("\n--- MAX: Car with the largest engine capacity ---");
                cars.stream()
                        .max(Comparator.comparingDouble(Car::engineCapacity))
                        .ifPresent(car -> System.out.println("Car with the largest engine capacity: " + car));



                // -----------------------------------------------------------
                // 7. HashMap - Agrupar manualmente por marca
                // -----------------------------------------------------------
                System.out.println("\n--- MANUAL GROUPING: Cars grouped by make using HashMap ---");
                Map<String, List<Car>> manualGroupByMake = new HashMap<>();
                cars.forEach(car -> {
                    manualGroupByMake
                            .computeIfAbsent(car.make(), k -> new ArrayList<>())
                            .add(car);

                });
                System.out.println("\nCars grouped by make (manual):");
                manualGroupByMake.forEach((make, carList) -> {
                    System.out.println("Make: " + make);
                    carList.forEach(System.out::println);
                });



                // -----------------------------------------------------------
                // 8. TreeMap ordenado alfabéticamente por marca
                // -----------------------------------------------------------
                System.out.println("\n--- SORTED GROUPING: Cars grouped by make using TreeMap ---");
                Map<String, List<Car>> sortedGroupByMake = new TreeMap<>(manualGroupByMake);
                System.out.println("\nCars grouped by make (sorted):");
                sortedGroupByMake.forEach((make, carList) -> {
                    System.out.println("Make: " + make);
                    carList.forEach(System.out::println);
                });


                // -----------------------------------------------------------
                // 9. STREAM: Promedio de cilindrada por marca
                // -----------------------------------------------------------
                System.out.println("\n--- AVERAGE: Average engine capacity by make ---");
                Map<String, Double> averageEngineByMake = cars.stream()
                        .collect(Collectors.groupingBy(Car::make,
                                Collectors.averagingDouble(Car::engineCapacity)));
                System.out.println("\nAverage engine capacity by make:");
                averageEngineByMake.forEach((make, avgEngine) ->
                    System.out.printf("Make: %s, Average Engine Capacity: %.2fL%n", make, avgEngine)
                );


                // -----------------------------------------------------------
                // 10. Interfaz personalizada CarFilter
                // -----------------------------------------------------------
                System.out.println("\n--- CUSTOM FILTER: Using CarFilter interface ---");
                CarFilter filter = car -> car.engineCapacity() > 2.0;
                CarFilter toyotaFilter = car -> car.make().equals("Toyota");

                List<Car> carsDec = cars.stream()
                        .filter(car -> filter.and(toyotaFilter).filter(car))
                        .toList();

                System.out.println("\nCars with engine capacity > 2.0L and make Toyota:");
                carsDec.forEach(System.out::println);

                // -----------------------------------------------------------
                // 11. STREAM: Convertir a Map<model, engineCapacity>
                // -
                System.out.println("\n--- STREAM TO MAP: Convert to Map<model, engineCapacity> ---");
                Map<String, Double> modelToEngineMap = cars.stream()
                        .collect(Collectors.toMap(Car::model, Car::engineCapacity));
                System.out.println("\nMap of model to engine capacity:");
                modelToEngineMap.forEach((model, engine) ->
                    System.out.printf("Model: %s, Engine Capacity: %.1fL%n", model, engine)
                );

                // -----------------------------------------------------------
                // 12. STREAM REDUCE: suma total de cilindrada
                // -----------------------------------------------------------
                System.out.println("\n--- STREAM REDUCE: Total engine capacity of all cars ---");
                double totalEngineCapacity = cars.stream()
                        .map(Car::engineCapacity)
                        .reduce(0.0, Double::sum);
                System.out.printf("\nTotal engine capacity of all cars: %.2fL%n", totalEngineCapacity);

                // -----------------------------------------------------------
                // 13. STREAM ADVANCED: Top 3 motores más grandes
                // -----------------------------------------------------------
                System.out.println("\n--- TOP 3: Cars with the largest engine capacities ---");
                List<Car> top3Engines = cars.stream()
                        .sorted(Comparator.comparingDouble(Car::engineCapacity).reversed())
                        .limit(3)
                        .toList();
                System.out.println("\nTop 3 cars with the largest engine capacities:");
                top3Engines.forEach(System.out::println);

                // -----------------------------------------------------------
                // 14. SET AVANZADO: Ordenar por modelo en TreeSet
                // -----------------------------------------------------------
                System.out.println("\n--- SORTED SET: Cars sorted by model in TreeSet ---");
                Set<Car> sortedByModelSet = new TreeSet<>(Comparator.comparing(Car::model));
                sortedByModelSet.addAll(cars);
                System.out.println("\nCars sorted by model:");
                sortedByModelSet.forEach(System.out::println);

                // -----------------------------------------------------------
                // 15. MAPA ANIDADO: marca → tipo → lista de autos
                // -----------------------------------------------------------
                System.out.println("\n--- NESTED MAP: Make -> Type -> List of Cars ---");
                Map<String, Map<String, List<Car>>> nestedMap = cars.stream()
                        .collect(Collectors.groupingBy(Car::make,
                                Collectors.groupingBy(Car::type)));
                System.out.println("\nNested map of cars by make and type:");
                nestedMap.forEach((make, typeMap) -> {
                    System.out.println("Make: " + make);
                    typeMap.forEach((type, carList) -> {
                        System.out.println("  Type: " + type);
                        carList.forEach(car -> System.out.println("    " + car));
                    });
                });

                // -----------------------------------------------------------
                // 8. TreeMap ordenado descendente alfabéticamente por marca
                // -----------------------------------------------------------
                System.out.println("\n--- REVERSED SORTED GROUPING: Cars grouped by make using TreeMap in reverse order ---");
                Map<String, List<Car>> reversedSortedGroupByMake = new TreeMap<>(Comparator.reverseOrder());
                reversedSortedGroupByMake.putAll(manualGroupByMake);
                System.out.println("\nCars grouped by make (reversed sorted):");


            }
}
