import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;

/*
 * Scenario: Employee Statistics System
 *
 * A company wants to analyse employee salaries.
 *
 * Requirements:
 * 1. Store employee salaries in a List.
 * 2. Count employees using count().
 * 3. Find minimum salary using min().
 * 4. Find maximum salary using max().
 * 5. Calculate average salary using average().
 * 6. Display the salary statistics.
 */

public class EmployeeStatistics {

    public static void main(String[] args) {

        List<Integer> salaries = Arrays.asList(
                30000, 45000, 60000, 75000, 90000
        );

        // Count the total number of employees.
        long totalEmployees = salaries.stream()
                .count();

        // Find minimum salary.
        OptionalInt minimumSalary = salaries.stream()
                .mapToInt(Integer::intValue)
                .min();

        // Find maximum salary.
        OptionalInt maximumSalary = salaries.stream()
                .mapToInt(Integer::intValue)
                .max();

        // Calculate average salary.
        OptionalDouble averageSalary = salaries.stream()
                .mapToInt(Integer::intValue)
                .average();

        System.out.println("Total Employees: " + totalEmployees);

        System.out.println("Minimum Salary: Rs. "
                + minimumSalary.orElse(0));

        System.out.println("Maximum Salary: Rs. "
                + maximumSalary.orElse(0));

        System.out.println("Average Salary: Rs. "
                + averageSalary.orElse(0));
    }
}