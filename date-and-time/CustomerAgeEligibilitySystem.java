
import java.time.*;
import java.time.format.DateTimeFormatter;

public class CustomerAgeEligibilitySystem {

    public static void generateCustomerReport(
            String customerName,
            String dobInput,
            LocalDate referenceDate) {

        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid customer name");
        }

        LocalDate dob = LocalDate.parse(dobInput);

        if (dob.isAfter(referenceDate)) {
            throw new IllegalArgumentException("Date of birth is in the future");
        }

        Period age = Period.between(dob, referenceDate);

        if (age.getYears() > 120) {
            throw new IllegalArgumentException("Maximum accepted age is 120");
        }

        int completedYears = age.getYears();

        boolean eligible = completedYears >= 18;

        // Calculate the next birthday
        int nextYear = referenceDate.getYear();

        LocalDate birthdayThisYear =
                getBirthday(dob, nextYear);

        LocalDate nextBirthday;

        if (birthdayThisYear.isAfter(referenceDate)) {
            nextBirthday = birthdayThisYear;
        } else {
            nextBirthday = getBirthday(dob, nextYear + 1);
        }

        long remainingDays =
                ChronoUnit.DAYS.between(referenceDate, nextBirthday);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMMM yyyy");

        System.out.println("\n========== CUSTOMER REPORT ==========");

        System.out.println("Customer Name: " + customerName);
        System.out.println("Date of Birth: " + dob.format(formatter));

        System.out.println("Current Age: "
                + age.getYears() + " Years, "
                + age.getMonths() + " Months, "
                + age.getDays() + " Days");

        System.out.println("Account Eligibility: "
                + (eligible ? "ELIGIBLE" : "NOT ELIGIBLE"));

        System.out.println("Next Birthday: "
                + nextBirthday.format(formatter));

        System.out.println("Days Remaining: " + remainingDays + " Days");

        System.out.println("Birth Year Leap Year: "
                + (dob.isLeapYear() ? "YES" : "NO"));

        System.out.println("=====================================");
    }

    // Handles February 29 birthdays
    private static LocalDate getBirthday(
            LocalDate dob, int year) {

        if (dob.getMonthValue() == 2 && dob.getDayOfMonth() == 29
                && !Year.isLeap(year)) {

            return LocalDate.of(year, 2, 28);
        }

        return LocalDate.of(
                year,
                dob.getMonthValue(),
                dob.getDayOfMonth()
        );
    }

    public static void main(String[] args) {

        generateCustomerReport(
                "Aman Verma",
                "2005-08-15",
                LocalDate.of(2026, 12, 2)
        );
    }
}
