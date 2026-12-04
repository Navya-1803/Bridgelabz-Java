
import java.util.*;

/*
 * Scenario: Hospital Health Report Management
 *
 * Use an upper-bounded wildcard to accept lists
 * containing any type that extends Number.
 */

public class HospitalHealthReportSystem {

    public static void displayMeasurements(
            List<? extends Number> measurements) {

        double total = 0;

        System.out.println("Health Measurements:");

        for (Number value : measurements) {

            System.out.println(value);

            total += value.doubleValue();
        }

        System.out.println("Total: " + total);
        System.out.println();
    }

    public static void main(String[] args) {

        List<Integer> heartRates =
                Arrays.asList(72, 75, 80);

        List<Double> temperatures =
                Arrays.asList(98.6, 99.1, 98.4);

        List<Float> oxygenLevels =
                Arrays.asList(96.0f, 97.0f, 98.0f);

        displayMeasurements(heartRates);
        displayMeasurements(temperatures);
        displayMeasurements(oxygenLevels);
    }
}
