
import java.util.*;
import java.util.stream.*;

public class EmployeeHierarchicalReporting {

    static class Employee {
        String employeeId;
        String name;
        String department;
        double salary;
        String managerId;

        Employee(String employeeId, String name,
                 String department, double salary,
                 String managerId) {

            if (employeeId == null || employeeId.trim().isEmpty()
                    || salary < 0
                    || employeeId.equals(managerId)) {
                throw new IllegalArgumentException(
                        "Invalid employee details");
            }

            this.employeeId = employeeId;
            this.name = name;
            this.department = department;
            this.salary = salary;
            this.managerId = managerId;
        }
    }

    static class EmployeeNotFoundException
            extends RuntimeException {

        EmployeeNotFoundException(String message) {
            super(message);
        }
    }

    static class EmployeeRepository {

        private final Map<String, Employee> employees =
                new HashMap<>();

        void addEmployee(Employee employee) {

            if (employees.containsKey(employee.employeeId)) {
                throw new IllegalArgumentException(
                        "Duplicate employee ID");
            }

            employees.put(employee.employeeId, employee);
        }

        Optional<Employee> findById(String employeeId) {
            return Optional.ofNullable(employees.get(employeeId));
        }

        Employee getEmployeeOrThrow(String employeeId) {
            return findById(employeeId)
                    .orElseThrow(() ->
                            new EmployeeNotFoundException(
                                    "Employee not found."));
        }

        // Validate missing managers and circular reporting
        void validateHierarchy() {

            for (Employee employee : employees.values()) {

                Set<String> visited = new HashSet<>();
                Employee current = employee;

                while (current.managerId != null) {

                    if (!visited.add(current.employeeId)) {
                        throw new IllegalArgumentException(
                                "Circular reporting relationship detected");
                    }

                    current = employees.get(current.managerId);

                    if (current == null) {
                        throw new IllegalArgumentException(
                                "Manager does not exist");
                    }
                }
            }
        }

        // Retrieve direct manager using flatMap()
        Optional<Employee> getDirectManager(Employee employee) {
            return Optional.ofNullable(employee.managerId)
                    .flatMap(this::findById);
        }

        // Retrieve manager's manager using another flatMap()
        Optional<Employee> getHigherManager(Employee employee) {
            return getDirectManager(employee)
                    .flatMap(this::getDirectManager);
        }
    }

    public static void main(String[] args) {

        EmployeeRepository repository = new EmployeeRepository();

        repository.addEmployee(new Employee(
                "E101", "Raj", "IT", 150000, "E102"));

        repository.addEmployee(new Employee(
                "E102", "Priya", "IT", 180000, "E103"));

        repository.addEmployee(new Employee(
                "E103", "Arjun", "IT", 220000, null));

        repository.addEmployee(new Employee(
                "E104", "Sneha", "HR", 90000, "E105"));

        repository.addEmployee(new Employee(
                "E105", "Kiran", "HR", 120000, null));

        repository.validateHierarchy();

        List<String> searchIds =
                Arrays.asList("E101", "E104", "E103", "E110");

        System.out.println("========== EMPLOYEE HIERARCHY ==========");

        for (String id : searchIds) {

            try {
                Employee employee = repository.getEmployeeOrThrow(id);

                System.out.println("\nEmployee: " + employee.name);

                Optional<Employee> directManager =
                        repository.getDirectManager(employee);

                Optional<Employee> higherManager =
                        repository.getHigherManager(employee);

                if (!directManager.isPresent()) {
                    System.out.println(
                            "Direct Manager: Not Available");

                    System.out.println(
                            "Hierarchy Status: TOP LEVEL EMPLOYEE");

                    continue;
                }

                System.out.println("Direct Manager: "
                        + directManager
                        .map(m -> m.name)
                        .orElse("Not Available"));

                System.out.println("Manager's Manager: "
                        + higherManager
                        .map(m -> m.name)
                        .orElse("Not Available"));

                // Filter managers earning more than ₹1,00,000
                Optional<Employee> highSalaryManager =
                        directManager.filter(m -> m.salary > 100000);

                highSalaryManager.ifPresent(m ->
                        System.out.println(
                                "Direct Manager Salary: " + m.salary));

                System.out.println("Hierarchy Status: "
                        + (higherManager.isPresent()
                        ? "COMPLETE" : "PARTIAL"));

            } catch (EmployeeNotFoundException e) {

                System.out.println("\nERROR: " + e.getMessage());
            }
        }
    }
}
