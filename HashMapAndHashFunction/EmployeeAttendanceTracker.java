import java.util.HashMap;
import java.util.Map;

/*
 * Scenario: Employee Attendance Tracker
 *
 * A company records employee IDs whenever employees enter the office.
 *
 * Requirements:
 * 1. Store employee IDs in an array.
 * 2. Use HashMap to maintain employee ID and attendance count.
 * 3. Increment the count whenever an ID appears again.
 * 4. Display the attendance count of each employee.
 * 5. Identify employees with multiple entries.
 */

public class EmployeeAttendanceTracker {

    public static void main(String[] args) {

        int[] employeeIds = {
                101, 102, 103, 101, 104, 102, 101, 105
        };

        HashMap<Integer, Integer> attendance = new HashMap<>();

        // Count employee entries.
        for (int id : employeeIds) {
            attendance.put(id, attendance.getOrDefault(id, 0) + 1);
        }

        System.out.println("Employee Attendance:");

        for (Map.Entry<Integer, Integer> entry : attendance.entrySet()) {

            System.out.println("Employee ID: " + entry.getKey()
                    + " | Entries: " + entry.getValue());

            // Identify employees with multiple entries.
            if (entry.getValue() > 1) {
                System.out.println("Multiple entries detected!");
            }
        }
    }
}