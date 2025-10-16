import java.util.Arrays;
import java.util.Random;

public class CarArrayExample {
    public static void main(String[] args) {
        int[] releaseYears = new int[50];
        Random random = new Random();

        for (int i = 0; i < releaseYears.length; i++) {
            releaseYears[i] = 2000 + random.nextInt(26);
        }

        System.out.println("Все годы выпуска: " + Arrays.toString(releaseYears));

        System.out.println("\nМашины после 2015 года:");
        for (int year : releaseYears) {
            if (year > 2015) {
                System.out.print(year + " ");
            }
        }

        int currentYear = 2024;
        double totalAge = 0;
        for (int year : releaseYears) {
            totalAge += (currentYear - year);
        }
        double averageAge = totalAge / releaseYears.length;

        System.out.println("\n\nСредний возраст авто: " + String.format("%.2f", averageAge) + " лет");
    }
}