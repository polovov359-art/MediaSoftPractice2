import java.util.*;

public class CarModelsExample {
    public static void main(String[] args) {
        List<String> carModels = new ArrayList<>(Arrays.asList(
                "Toyota Camry", "BMW X5", "Tesla Model S", "Honda Civic",
                "Toyota Camry", "Tesla Model 3", "Audi A4", "BMW X5"
        ));

        System.out.println("Исходный список: " + carModels);
        Set<String> uniqueModels = new LinkedHashSet<>(carModels);
        List<String> sortedModels = new ArrayList<>(uniqueModels);

        sortedModels.sort(Collections.reverseOrder());

        System.out.println("После удаления дубликатов и сортировки: " + sortedModels);

        List<String> finalModels = new ArrayList<>();
        for (String model : sortedModels) {
            if (model.contains("Tesla")) {
                finalModels.add("ELECTRO_CAR");
            } else {
                finalModels.add(model);
            }
        }

        System.out.println("После замены Tesla: " + finalModels);

        Set<String> finalSet = new HashSet<>(finalModels);
        System.out.println("Финальный Set: " + finalSet);
    }
}