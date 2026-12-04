
import java.util.*;
import java.util.function.Consumer;

/*
 * Scenario: Hospital Patient Information System
 *
 * Use Consumer and a lambda expression to process
 * and display multiple patient names.
 */

public class PatientInformationSystem {

    public static void main(String[] args) {

        List<String> patients =
                Arrays.asList("Rahul", "Priya", "Amit");

        Consumer<String> patientWelcome =
                name -> System.out.println(
                        "Welcome Patient: " + name
                );

        patients.forEach(patientWelcome);
    }
}
