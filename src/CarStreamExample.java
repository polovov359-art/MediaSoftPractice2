import java.util.*;
import java.util.stream.Collectors;

public class CarStreamExample {
    public static void main(String[] args) {
        List<Car> cars = Arrays.asList(
                new Car("VIN001", "Camry", "Toyota", 2020, 45000, 25000),
                new Car("VIN002", "X5", "BMW", 2022, 35000, 65000),
                new Car("VIN003", "Model S", "Tesla", 2023, 15000, 80000),
                new Car("VIN004", "Civic", "Honda", 2019, 60000, 22000),
                new Car("VIN005", "A4", "Audi", 2021, 48000, 45000),
                new Car("VIN006", "Rio", "Kia", 2018, 55000, 18000),
                new Car("VIN007", "Model 3", "Tesla", 2023, 8000, 55000)
        );

        System.out.println("Машины с пробегом < 50.000 км:");
        cars.stream()
                .filter(car -> car.getMileage() < 50000)
                .forEach(car -> System.out.println(car.getModel() + " - " + car.getMileage() + " км"));

        System.out.println("\nТоп-3 самые дорогие машины:");
        cars.stream()
                .sorted((c1, c2) -> Double.compare(c2.getPrice(), c1.getPrice()))
                .limit(3)
                .forEach(car -> System.out.println(car.getModel() + " - $" + car.getPrice()));

        double averageMileage = cars.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0);
        System.out.println("\nСредний пробег всех машин: " + String.format("%.2f", averageMileage) + " км");

        Map<String, List<Car>> carsByManufacturer = cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));

        System.out.println("\nМашины сгруппированные по производителю:");
        carsByManufacturer.forEach((manufacturer, carList) -> {
            System.out.println(manufacturer + ": " +
                    carList.stream()
                            .map(Car::getModel)
                            .collect(Collectors.joining(", ")));
        });
    }
}