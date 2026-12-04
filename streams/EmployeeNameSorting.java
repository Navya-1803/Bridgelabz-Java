import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
 * Scenario: Employee Name Sorting System
 *
 * An HR department wants to generate an alphabetical
 * employee directory.
 *
 * Requirements:
 * 1. Store employee names in a List.
 * 2. Convert names into uppercase using map().
 * 3. Sort names alphabetically using sorted().
 * 4. Collect results into a new List.
 * 5. Display the employee directory.
 */

public class EmployeeNameSorting {

    public static void main(String[] args) {

        List<String> employees = Arrays.asList(
                "rahul", "priya", "amit", "sneha", "karan"
        );

        // Convert names to uppercase and sort alphabetically.
        List<String> sortedEmployees = employees.stream()
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Employee Directory:");

        sortedEmployees.forEach(System.out::println);
    }
}
