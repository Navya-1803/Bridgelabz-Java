
package FileIO;

import java.io.*;
import java.util.*;

public class EmployeeSerializationSystem {

    static class Employee implements Serializable {

        private static final long serialVersionUID = 1L;

        String employeeId;
        String name;
        double salary;

        Employee(String employeeId, String name, double salary) {

            if (employeeId == null || employeeId.trim().isEmpty()
                    || name == null || name.trim().isEmpty()
                    || salary < 0) {

                throw new IllegalArgumentException(
                        "Invalid employee details");
            }

            this.employeeId = employeeId;
            this.name = name;
            this.salary = salary;
        }

        @Override
        public String toString() {

            return employeeId + " - " + name
                    + " - Salary: " + salary;
        }
    }

    // Serialize employee objects
    public static void saveEmployees(
            String fileName,
            List<Employee> employees) throws IOException {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(fileName))) {

            output.writeObject(employees);
        }
    }

    // Deserialize employee objects
    @SuppressWarnings("unchecked")
    public static List<Employee> loadEmployees(String fileName)
            throws IOException, ClassNotFoundException {

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(fileName))) {

            return (List<Employee>) input.readObject();
        }
    }

    public static void main(String[] args)
            throws IOException, ClassNotFoundException {

        String fileName = "employees.dat";

        List<Employee> employees = Arrays.asList(
                new Employee("EMP101", "Rahul", 50000),
                new Employee("EMP102", "Priya", 60000)
        );

        saveEmployees(fileName, employees);

        List<Employee> restoredEmployees =
                loadEmployees(fileName);

        System.out.println("===== RESTORED EMPLOYEES =====");

        restoredEmployees.forEach(System.out::println);
    }
}
