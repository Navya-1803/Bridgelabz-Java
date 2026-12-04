
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class EmployeeLeaveManagement {

    public static void calculateLeave(
            String employeeId,
            String employeeName,
            String leaveType,
            String startInput,
            String endInput,
            int leaveBalance,
            List<String> holidayInputs) {

        if (employeeId == null || employeeId.trim().isEmpty()
                || employeeName == null
                || employeeName.trim().length() < 3) {
            throw new IllegalArgumentException("Invalid employee details");
        }

        if (!Arrays.asList("CASUAL", "SICK", "EARNED")
                .contains(leaveType)) {
            throw new IllegalArgumentException("Invalid leave type");
        }

        if (leaveBalance < 0 || holidayInputs.size() > 20) {
            throw new IllegalArgumentException("Invalid leave balance or holidays");
        }

        LocalDate start = LocalDate.parse(startInput);
        LocalDate end = LocalDate.parse(endInput);

        if (start.isAfter(end)) {
            throw new IllegalArgumentException("Invalid date range");
        }

        long calendarDays = ChronoUnit.DAYS.between(start, end) + 1;

        if (calendarDays > 60) {
            throw new IllegalArgumentException("Leave period exceeds 60 days");
        }

        // Store holidays in a Set to remove duplicates
        Set<LocalDate> holidays = new HashSet<>();

        for (String holiday : holidayInputs) {
            holidays.add(LocalDate.parse(holiday));
        }

        List<String> excludedDates = new ArrayList<>();
        int workingDays = 0;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Iterate through every date, including start and end
        for (LocalDate date = start;
             !date.isAfter(end);
             date = date.plusDays(1)) {

            DayOfWeek day = date.getDayOfWeek();

            if (holidays.contains(date)) {
                excludedDates.add(
                        date.format(formatter) + " : Company Holiday");
            } else if (day == DayOfWeek.SATURDAY) {
                excludedDates.add(
                        date.format(formatter) + " : Saturday");
            } else if (day == DayOfWeek.SUNDAY) {
                excludedDates.add(
                        date.format(formatter) + " : Sunday");
            } else {
                workingDays++;
            }
        }

        boolean approved = leaveBalance >= workingDays;

        int remainingBalance = approved
                ? leaveBalance - workingDays
                : leaveBalance;

        System.out.println("\n========== LEAVE REPORT ==========");

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Leave Type: " + leaveType);
        System.out.println("Start Date: " + start);
        System.out.println("End Date: " + end);

        System.out.println("Total Calendar Days: " + calendarDays);
        System.out.println("Working Days: " + workingDays);

        System.out.println("\nExcluded Dates:");

        for (String excluded : excludedDates) {
            System.out.println(excluded);
        }

        System.out.println("\nLeave Balance Before: "
                + leaveBalance + " Days");

        System.out.println("Leave Deducted: "
                + (approved ? workingDays : 0) + " Days");

        System.out.println("Leave Balance After: "
                + remainingBalance + " Days");

        System.out.println("Leave Status: "
                + (approved ? "APPROVED" : "REJECTED"));

        System.out.println("==================================");
    }

    public static void main(String[] args) {

        List<String> holidays =
                Arrays.asList("2026-12-25");

        calculateLeave(
                "EMP102",
                "Rahul Sharma",
                "CASUAL",
                "2026-12-21",
                "2026-12-27",
                10,
                holidays
        );
    }
}
