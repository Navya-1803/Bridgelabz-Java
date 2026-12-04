import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/*
 * Scenario: Custom Employee HashMap
 *
 * A company wants to store employee records using Employee objects
 * as keys in a HashMap.
 *
 * Requirements:
 * 1. Employee contains employeeId and employeeName.
 * 2. Override hashCode() using employeeId.
 * 3. Override equals() to compare employee IDs.
 * 4. Store Employee objects as HashMap keys.
 * 5. Insert an employee with an existing ID but a different name.
 * 6. Demonstrate how HashMap identifies duplicate keys.
 */

class Employee {

    private int employeeId;
    private String employeeName;

    Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    // Generate hash code using employee ID.
    @Override
    public int hashCode() {
        return Integer.hashCode(employeeId);
    }

    // Compare employee objects using employee ID.
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Employee)) {
            return false;
        }

        Employee other = (Employee) obj;

        return this.employeeId == other.employeeId;
    }

    @Override
    public String toString() {
        return employeeId + " - " + employeeName;
    }
}

public class EmployeeHashMapSystem {

    public static void main(String[] args) {

        HashMap<Employee, String> employeeMap = new HashMap<>();

        Employee e1 = new Employee(101, "Rahul");
        Employee e2 = new Employee(102, "Priya");
        Employee e3 = new Employee(103, "Amit");

        employeeMap.put(e1, "IT");
        employeeMap.put(e2, "HR");
        employeeMap.put(e3, "Finance");

        // Same employee ID as e1, but a different name.
        Employee e4 = new Employee(101, "Rahul Sharma");

        // HashMap finds an equal key and replaces its value.
        employeeMap.put(e4, "Development");

        System.out.println("Employee Records:");

        for (Map.Entry<Employee, String> entry :
                employeeMap.entrySet()) {

            System.out.println("Employee: " + entry.getKey()
                    + " | Department: " + entry.getValue());
        }

        System.out.println("\nTotal Employees: " + employeeMap.size());

        // Check whether another object with the same ID exists.
        System.out.println("Employee with ID 101 exists: "
                + employeeMap.containsKey(
                new Employee(101, "Another Name")));
    }
}
