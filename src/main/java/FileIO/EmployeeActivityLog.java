
package FileIO;

import java.io.*;

public class EmployeeActivityLog {

    // Append an activity to the log file
    public static void logActivity(
            String fileName,
            String employeeId,
            String activity) throws IOException {

        if (employeeId == null || employeeId.trim().isEmpty()
                || activity == null || activity.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Employee ID and activity are required");
        }

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(fileName, true))) {

            writer.write(employeeId + " - " + activity);
            writer.newLine();
        }
    }

    // Read activity logs
    public static String readLogs(String fileName)
            throws IOException {

        StringBuilder logs = new StringBuilder();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {
                logs.append(line).append("\n");
            }
        }

        return logs.toString();
    }

    public static void main(String[] args) throws IOException {

        String fileName = "activity.log";

        logActivity(fileName, "EMP101", "Logged In");
        logActivity(fileName, "EMP101", "Completed Task");
        logActivity(fileName, "EMP102", "Logged Out");

        System.out.println("===== EMPLOYEE ACTIVITY LOG =====");

        System.out.println(readLogs(fileName));
    }
}
