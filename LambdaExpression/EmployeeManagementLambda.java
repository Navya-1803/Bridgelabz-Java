
/*
 * Scenario: Employee Management System
 *
 * Use a lambda expression to implement the Runnable
 * functional interface and display employee details.
 */

public class EmployeeManagementLambda {

    public static void main(String[] args) {

        Runnable employeeTask = () -> {

            System.out.println("Employee Name: Rahul");
            System.out.println("Employee ID: 101");
            System.out.println("Department: IT");
        };

        Thread thread = new Thread(employeeTask);

        thread.start();
    }
}
