import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 * Scenario: Department-wise Employee Grouping
 *
 * A company wants to group employees according to departments.
 *
 * Requirements:
 * 1. Create an Employee class.
 * 2. Store employee name and department.
 * 3. Create a List of Employee objects.
 * 4. Use groupingBy() to group employees by department.
 * 5. Display department-wise employee names.
 */

class Employee {

    private String name;
    private String department;

    Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }
}

public class DepartmentWiseGrouping {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Rahul", "IT"),
                new Employee("Priya", "HR"),
                new Employee("Amit", "IT"),
                new Employee("Sneha", "Finance"),
                new Employee("Karan", "HR")
        );

        // Group employees according to department.
        Map<String, List<Employee>> groupedEmployees =
                employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment
                        ));

        // Display department-wise employee names.
        groupedEmployees.forEach((department, employeeList) -> {

            System.out.println("\nDepartment: " + department);

            employeeList.forEach(employee ->
                    System.out.println(employee.getName())
            );
        });
    }
}