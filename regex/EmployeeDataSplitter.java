
/*
 * Scenario: Employee Data Processing
 *
 * Split employee information using multiple delimiters
 * such as commas, semicolons, and spaces.
 */

public class EmployeeDataSplitter {

    public static void main(String[] args) {

        String employeeData =
                "Rahul,101;IT Priya,102;HR";

        String[] details =
                employeeData.split("[,; ]+");

        System.out.println("Employee Information:");

        for (String detail : details) {

            System.out.println(detail);
        }
    }
}
