import java.util.Arrays;
import java.util.List;

/*
 * Scenario: Employee Salary Filter
 *
 * A company wants to identify employees earning
 * more than Rs. 50,000.
 *
 * Requirements:
 * 1. Store employee salaries in a List.
 * 2. Use filter() to select salaries greater than 50000.
 * 3. Use forEach() to display qualifying salaries.
 * 4. Use count() to count qualifying employees.
 */

public class EmployeeSalaryFilter {

    public static void main(String[] args) {

        List<Integer> salaries = Arrays.asList(
                30000, 55000, 70000, 45000, 90000, 60000
        );

        System.out.println("Employees earning above 50000:");

        // Filter salaries greater than 50000.
        salaries.stream()
                .filter(salary -> salary > 50000)
                .forEach(System.out::println);

        // Count qualifying employees.
        long count = salaries.stream()
                .filter(salary -> salary > 50000)
                .count();

        System.out.println("Total Employees: " + count);
    }
}