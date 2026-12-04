
import java.time.*;
import java.time.format.DateTimeFormatter;

public class EmployeeAttendanceSystem {

    private static final LocalTime OFFICE_START =
            LocalTime.of(9, 0);

    private static final Duration REQUIRED_HOURS =
            Duration.ofHours(8);

    public static void generateReport(
            String employeeId,
            String employeeName,
            String date,
            String checkIn,
            String checkOut) {

        // Validate employee details
        if (employeeId == null || employeeId.trim().isEmpty()
                || employeeName == null
                || employeeName.trim().length() < 3) {
            throw new IllegalArgumentException(
                    "Invalid employee details");
        }

        LocalDate attendanceDate = LocalDate.parse(date);
        LocalTime inTime = LocalTime.parse(checkIn);
        LocalTime outTime = LocalTime.parse(checkOut);

        // Check-out must be after check-in
        if (!outTime.isAfter(inTime)) {
            throw new IllegalArgumentException(
                    "Invalid check-out time");
        }

        Duration workingDuration =
                Duration.between(inTime, outTime);

        if (workingDuration.compareTo(Duration.ofHours(16)) > 0) {
            throw new IllegalArgumentException(
                    "Working duration cannot exceed 16 hours");
        }

        boolean onTime = !inTime.isAfter(OFFICE_START);

        boolean completed =
                workingDuration.compareTo(REQUIRED_HOURS) >= 0;

        Duration remaining = completed
                ? Duration.ZERO
                : REQUIRED_HOURS.minus(workingDuration);

        DateTimeFormatter dateFormat =
                DateTimeFormatter.ofPattern("dd MMMM yyyy");

        DateTimeFormatter timeFormat =
                DateTimeFormatter.ofPattern("hh:mm a");

        System.out.println("\n========== ATTENDANCE REPORT ==========");

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Attendance Date: "
                + attendanceDate.format(dateFormat));
        System.out.println("Day: " + attendanceDate.getDayOfWeek());

        System.out.println("Check-in Time: "
                + inTime.format(timeFormat));

        System.out.println("Check-out Time: "
                + outTime.format(timeFormat));

        System.out.println("Arrival Status: "
                + (onTime ? "ON TIME" : "LATE"));

        System.out.println("Total Working Hours: "
                + workingDuration.toHours() + " Hours "
                + workingDuration.toMinutesPart() + " Minutes");

        System.out.println("Required Working Hours: 8 Hours");

        System.out.println("Working Hours Status: "
                + (completed ? "COMPLETED" : "INSUFFICIENT"));

        if (!completed) {
            System.out.println("Remaining Duration: "
                    + remaining.toHours() + " Hours "
                    + remaining.toMinutesPart() + " Minutes");
        }

        System.out.println("=======================================");
    }

    public static void main(String[] args) {

        generateReport(
                "EMP101",
                "Rahul Sharma",
                "2026-12-02",
                "09:15",
                "18:00"
        );
    }
}
