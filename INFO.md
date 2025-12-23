import java.util.*;
import java.util.function.*;
import java.util.stream.*;

// ------------------------------
//  RECORD PRINCIPAL
// ------------------------------
public record Car(String type, String model, String make, double engineCapacity) {}

// ------------------------------
//  INTERFAZ PERSONALIZADA
// ------------------------------
@FunctionalInterface
interface CarFilter {
boolean filter(Car car);

    // método extra default (Java 8+)
    default CarFilter and(CarFilter other) {
        return c -> this.filter(c) && other.filter(c);
    }
}

public class CarAdvancedExamples {

    public static void main(String[] args) {

        // ------------------------------
        // LISTA BASE DE 20 AUTOS
        ------------------------------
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
        // -----------------------------------------------------------
        List<Car> highCapacity = cars.stream()
                .filter(c -> c.engineCapacity() > 2.0)
                .toList();

        System.out.println("\nAutos con cilindrada > 2.0L:");
        highCapacity.forEach(System.out::println);

        // -----------------------------------------------------------
        // 2. STREAM + MAP: Convertir a solo modelos
        // -----------------------------------------------------------
        List<String> models = cars.stream()
                .map(Car::model)
                .toList();

        System.out.println("\nModelos de autos:");
        models.forEach(System.out::println);

        // -----------------------------------------------------------
        // 3. STREAM + SET: Obtener marcas únicas
        // -----------------------------------------------------------
        Set<String> uniqueMakes = cars.stream()
                .map(Car::make)
                .collect(Collectors.toCollection(TreeSet::new));

        System.out.println("\nMarcas únicas:");
        uniqueMakes.forEach(System.out::println);

        // -----------------------------------------------------------
        // 4. AGRUPAR: Map<String, List<Car>> agrupado por marca
        // -----------------------------------------------------------
        Map<String, List<Car>> byMake = cars.stream()
                .collect(Collectors.groupingBy(Car::make));

        System.out.println("\nAgrupados por marca:");
        byMake.forEach((make, carList) -> {
            System.out.println("Marca: " + make);
            carList.forEach(c -> System.out.println("  → " + c.model()));
        });

        // -----------------------------------------------------------
        // 5. CONTAR: Map<String, Long> cantidad por tipo
        // -----------------------------------------------------------
        Map<String, Long> countByType = cars.stream()
                .collect(Collectors.groupingBy(Car::type, Collectors.counting()));

        System.out.println("\nCantidad por tipo:");
        System.out.println(countByType);

        // -----------------------------------------------------------
        // 6. MAX / MIN: Auto con motor más grande
        // -----------------------------------------------------------
        Car maxEngine = cars.stream()
                .max(Comparator.comparing(Car::engineCapacity))
                .orElse(null);

        System.out.println("\nMayor cilindrada:");
        System.out.println(maxEngine);

        // -----------------------------------------------------------
        // 7. HashMap - Agrupar manualmente por marca
        // -----------------------------------------------------------
        Map<String, Set<Car>> mapMakeSet = new HashMap<>();
        cars.forEach(c -> mapMakeSet.computeIfAbsent(c.make(), k -> new HashSet<>()).add(c));

        System.out.println("\nHashMap<Marca, Set<Car>>:");
        mapMakeSet.forEach((make, set) -> System.out.println(make + " -> " + set.size()));

        // -----------------------------------------------------------
        // 8. TreeMap ordenado alfabéticamente por marca
        // -----------------------------------------------------------
        TreeMap<String, List<Car>> sortedMap = new TreeMap<>(byMake);
        System.out.println("\nTreeMap ordenado por marca:");
        sortedMap.forEach((k, v) -> System.out.println(k + " -> " + v.size()));

        // -----------------------------------------------------------
        // 9. STREAM: Promedio de cilindrada por marca
        // -----------------------------------------------------------
        Map<String, Double> avgByMake =
                cars.stream().collect(Collectors.groupingBy(Car::make,
                        Collectors.averagingDouble(Car::engineCapacity)));

        System.out.println("\nPromedio de cilindrada por marca:");
        System.out.println(avgByMake);

        // -----------------------------------------------------------
        // 10. Interfaz personalizada CarFilter
        // -----------------------------------------------------------
        CarFilter toyotaFilter = c -> c.make().equals("Toyota");
        CarFilter highEngine = c -> c.engineCapacity() > 2.0;

        List<Car> filteredCustom = cars.stream()
                .filter(toyotaFilter.and(highEngine)::filter)
                .toList();

        System.out.println("\nCarFilter personalizado (Toyota & >2.0L):");
        filteredCustom.forEach(System.out::println);

        // -----------------------------------------------------------
        // 11. STREAM: Convertir a Map<model, engineCapacity>
        // -----------------------------------------------------------
        Map<String, Double> modelToEngine = cars.stream()
                .collect(Collectors.toMap(
                        Car::model,
                        Car::engineCapacity,
                        (a, b) -> a, // merge
                        LinkedHashMap::new
                ));

        System.out.println("\nMap modelo → motor:");
        System.out.println(modelToEngine);

        // -----------------------------------------------------------
        // 12. STREAM REDUCE: suma total de cilindrada
        // -----------------------------------------------------------
        double totalCapacity = cars.stream()
                .map(Car::engineCapacity)
                .reduce(0.0, Double::sum);

        System.out.println("\nCilindrada total:");
        System.out.println(totalCapacity + " L");

        // -----------------------------------------------------------
        // 13. STREAM ADVANCED: Top 3 motores más grandes
        // -----------------------------------------------------------
        List<Car> top3Engines = cars.stream()
                .sorted(Comparator.comparing(Car::engineCapacity).reversed())
                .limit(3)
                .toList();

        System.out.println("\nTop 3 motores más grandes:");
        top3Engines.forEach(System.out::println);

        // -----------------------------------------------------------
        // 14. SET AVANZADO: Ordenar por modelo en TreeSet
        // -----------------------------------------------------------
        Set<Car> sortedByModel = new TreeSet<>(Comparator.comparing(Car::model));
        sortedByModel.addAll(cars);

        System.out.println("\nTreeSet ordenado por modelo:");
        sortedByModel.forEach(System.out::println);

        // -----------------------------------------------------------
        // 15. MAPA ANIDADO: marca → tipo → lista de autos
        // -----------------------------------------------------------
        Map<String, Map<String, List<Car>>> nested =
                cars.stream().collect(
                        Collectors.groupingBy(Car::make,
                                Collectors.groupingBy(Car::type))
                );

        System.out.println("\nMapa Anidado Marca → Tipo → Autos:");
        nested.forEach((make, typeMap) -> {
            System.out.println("\nMarca: " + make);
            typeMap.forEach((type, list) ->
                    System.out.println("  Tipo " + type + ": " + list.size() + " autos"));
        });

    }
}
