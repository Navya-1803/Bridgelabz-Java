
import java.time.*;
import java.time.format.DateTimeFormatter;

public class InternationalFlightScheduler {

    public static void calculateFlight(
            String flightNumber,
            String departureCity,
            String departureZone,
            String departureDate,
            String departureTime,
            String destinationCity,
            String destinationZone,
            int hours,
            int minutes) {

        int totalMinutes = hours * 60 + minutes;

        if (totalMinutes < 30 || totalMinutes > 1440) {
            throw new IllegalArgumentException("Invalid flight duration");
        }

        try {
            ZoneId sourceZone = ZoneId.of(departureZone);
            ZoneId targetZone = ZoneId.of(destinationZone);

            LocalDate date = LocalDate.parse(departureDate);
            LocalTime time = LocalTime.parse(departureTime);

            LocalDateTime localDeparture =
                    LocalDateTime.of(date, time);

            ZonedDateTime departure =
                    localDeparture.atZone(sourceZone);

            // Convert departure into a global instant
            Instant departureInstant = departure.toInstant();

            Duration flightDuration =
                    Duration.ofMinutes(totalMinutes);

            // Add actual elapsed flight time
            Instant arrivalInstant =
                    departureInstant.plus(flightDuration);

            // Convert arrival instant into destination zone
            ZonedDateTime arrival =
                    arrivalInstant.atZone(targetZone);

            DateTimeFormatter dateFormat =
                    DateTimeFormatter.ofPattern("dd MMMM yyyy");

            DateTimeFormatter timeFormat =
                    DateTimeFormatter.ofPattern("hh:mm a");

            System.out.println("\n========== FLIGHT DETAILS ==========");

            System.out.println("Flight Number: " + flightNumber);

            System.out.println("\nDeparture:");
            System.out.println("City: " + departureCity);
            System.out.println("Date: "
                    + departure.format(dateFormat));
            System.out.println("Time: "
                    + departure.format(timeFormat));
            System.out.println("Time Zone: " + sourceZone);

            System.out.println("\nArrival:");
            System.out.println("City: " + destinationCity);
            System.out.println("Date: "
                    + arrival.format(dateFormat));
            System.out.println("Time: "
                    + arrival.format(timeFormat));
            System.out.println("Time Zone: " + targetZone);

            System.out.println("\nFlight Duration: "
                    + hours + " Hours " + minutes + " Minutes");

            System.out.println("Arrival Status: "
                    + (arrival.toLocalDate().isAfter(
                    departure.toLocalDate())
                    ? "NEXT DAY" : "SAME DAY"));

            System.out.println("====================================");

        } catch (DateTimeException e) {
            throw new IllegalArgumentException(
                    "Invalid date, time, or time zone");
        }
    }

    public static void main(String[] args) {

        calculateFlight(
                "AI101",
                "Kolkata",
                "Asia/Kolkata",
                "2026-12-02",
                "22:00",
                "London",
                "Europe/London",
                8,
                0
        );
    }
}
