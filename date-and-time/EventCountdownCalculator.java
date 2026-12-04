
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class EventCountdownCalculator {

    public static void generateEventDetails(
            String eventName,
            String registrationDate,
            int daysUntilEvent,
            LocalDate referenceDate) {

        if (eventName == null || eventName.trim().isEmpty()) {
            throw new IllegalArgumentException("Event name cannot be empty");
        }

        if (daysUntilEvent < 1 || daysUntilEvent > 365) {
            throw new IllegalArgumentException("Invalid number of days");
        }

        LocalDate registration =
                LocalDate.parse(registrationDate);

        // Calculate event date
        LocalDate eventDate =
                registration.plusDays(daysUntilEvent);

        long totalDays =
                ChronoUnit.DAYS.between(registration, eventDate);

        long remainingDays =
                ChronoUnit.DAYS.between(referenceDate, eventDate);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMMM yyyy");

        System.out.println("\n========== EVENT DETAILS ==========");

        System.out.println("Event Name: " + eventName);
        System.out.println("Registration Date: "
                + registration.format(formatter));
        System.out.println("Event Date: "
                + eventDate.format(formatter));
        System.out.println("Event Day: "
                + eventDate.getDayOfWeek());
        System.out.println("Total Days Between Registration and Event: "
                + totalDays);
        System.out.println("Event Year: " + eventDate.getYear());

        System.out.println("Leap Year: "
                + (eventDate.isLeapYear() ? "YES" : "NO"));

        if (remainingDays >= 0) {
            System.out.println("Remaining Days: " + remainingDays);
        } else {
            System.out.println("Event has already passed");
        }

        System.out.println("===================================");
    }

    public static void main(String[] args) {

        generateEventDetails(
                "Annual Tech Fest",
                "2026-12-02",
                45,
                LocalDate.of(2026, 12, 2)
        );
    }
}
