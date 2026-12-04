
import java.time.*;
import java.time.format.DateTimeFormatter;

public class MovieScheduleCalculator {

    public static void calculateMovieSchedule(
            String movieName,
            String startDate,
            String startTime,
            int hours,
            int minutes) {

        if (movieName == null || movieName.trim().isEmpty()) {
            throw new IllegalArgumentException("Movie name cannot be empty");
        }

        int totalMinutes = hours * 60 + minutes;

        if (hours < 0 || minutes < 0 || minutes > 59
                || totalMinutes < 1 || totalMinutes > 300) {
            throw new IllegalArgumentException("Invalid movie duration");
        }

        LocalDate date = LocalDate.parse(startDate);
        LocalTime time = LocalTime.parse(startTime);

        LocalDateTime startDateTime =
                LocalDateTime.of(date, time);

        Duration duration = Duration.ofMinutes(totalMinutes);

        // Add duration to starting date and time
        LocalDateTime endDateTime =
                startDateTime.plus(duration);

        DateTimeFormatter dateFormat =
                DateTimeFormatter.ofPattern("dd MMMM yyyy");

        DateTimeFormatter timeFormat =
                DateTimeFormatter.ofPattern("hh:mm a");

        System.out.println("\n========== MOVIE SCHEDULE ==========");

        System.out.println("Movie Name: " + movieName);
        System.out.println("Starting Date: "
                + date.format(dateFormat));
        System.out.println("Starting Time: "
                + time.format(timeFormat));

        System.out.println("Movie Duration: "
                + hours + " Hours " + minutes + " Minutes");

        System.out.println("Ending Date: "
                + endDateTime.toLocalDate().format(dateFormat));

        System.out.println("Ending Time: "
                + endDateTime.toLocalTime().format(timeFormat));

        System.out.println("Show Status: "
                + (endDateTime.toLocalDate().isAfter(date)
                ? "ENDS NEXT DAY" : "ENDS SAME DAY"));

        System.out.println("===================================");
    }

    public static void main(String[] args) {

        calculateMovieSchedule(
                "Interstellar",
                "2026-12-02",
                "22:30",
                2,
                30
        );
    }
}
