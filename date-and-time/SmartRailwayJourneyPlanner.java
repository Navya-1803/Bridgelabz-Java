
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class SmartRailwayJourneyPlanner {

    static class Train {

        String trainNumber;
        String trainName;
        String from;
        String to;

        LocalDateTime departure;
        LocalDateTime arrival;

        Train(
                String trainNumber,
                String trainName,
                String from,
                String to,
                String departure,
                String arrival) {

            this.trainNumber = trainNumber;
            this.trainName = trainName;
            this.from = from;
            this.to = to;

            this.departure = LocalDateTime.parse(
                    departure.replace(" ", "T"));

            this.arrival = LocalDateTime.parse(
                    arrival.replace(" ", "T"));

            if (from == null || from.trim().isEmpty()
                    || to == null || to.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Station names cannot be empty");
            }

            if (!this.arrival.isAfter(this.departure)) {
                throw new IllegalArgumentException(
                        "Arrival must be after departure");
            }
        }

        Duration getTravelDuration() {
            return Duration.between(departure, arrival);
        }
    }

    private static String formatDuration(Duration duration) {

        long totalMinutes = duration.toMinutes();

        return totalMinutes / 60 + " Hours "
                + totalMinutes % 60 + " Minutes";
    }

    public static void generateItinerary(
            String passengerName,
            String source,
            String destination,
            String journeyDate,
            List<Train> trains) {

        if (trains.isEmpty() || trains.size() > 10) {
            throw new IllegalArgumentException(
                    "Journey must contain 1 to 10 trains");
        }

        LocalDate requestedDate = LocalDate.parse(journeyDate);

        Set<String> trainNumbers = new HashSet<>();

        // Validate unique train numbers
        for (Train train : trains) {

            if (!trainNumbers.add(train.trainNumber)) {
                throw new IllegalArgumentException(
                        "Duplicate train number: " + train.trainNumber);
            }
        }

        // Sort trains by departure date and time
        trains.sort(
                Comparator.comparing(train -> train.departure)
        );

        // First train must start at requested source
        if (!trains.get(0).from.equalsIgnoreCase(source)) {
            throw new IllegalArgumentException(
                    "Journey does not start at requested source");
        }

        if (!trains.get(0).departure.toLocalDate()
                .equals(requestedDate)) {
            throw new IllegalArgumentException(
                    "First train departure date does not match journey date");
        }

        // Final train must reach requested destination
        Train lastTrain = trains.get(trains.size() - 1);

        if (!lastTrain.to.equalsIgnoreCase(destination)) {
            throw new IllegalArgumentException(
                    "Journey does not reach requested destination");
        }

        long totalTrainMinutes = 0;
        long totalWaitingMinutes = 0;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");

        System.out.println("\n========== JOURNEY ITINERARY ==========");

        System.out.println("Passenger: " + passengerName);
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);
        System.out.println("Journey Date: " + requestedDate);
        System.out.println("Journey Status: VALID");

        for (int i = 0; i < trains.size(); i++) {

            Train current = trains.get(i);

            // Calculate train duration
            Duration travelDuration =
                    current.getTravelDuration();

            totalTrainMinutes += travelDuration.toMinutes();

            System.out.println("\nTrain " + (i + 1) + ": "
                    + current.trainName + " (" + current.trainNumber + ")");

            System.out.println(current.from + " -> " + current.to);

            System.out.println("Departure: "
                    + current.departure.format(formatter));

            System.out.println("Arrival: "
                    + current.arrival.format(formatter));

            System.out.println("Train Duration: "
                    + formatDuration(travelDuration));

            // Validate connection to next train
            if (i < trains.size() - 1) {

                Train next = trains.get(i + 1);

                if (!current.to.equalsIgnoreCase(next.from)) {
                    throw new IllegalArgumentException(
                            "Invalid route: Next train must depart from "
                                    + current.to);
                }

                if (next.departure.isBefore(current.arrival)) {
                    throw new IllegalArgumentException(
                            "Next train departs before previous arrival");
                }

                Duration waiting =
                        Duration.between(
                                current.arrival,
                                next.departure
                        );

                long waitingMinutes = waiting.toMinutes();

                if (waitingMinutes < 30 || waitingMinutes > 360) {
                    throw new IllegalArgumentException(
                            "Invalid connection gap at " + current.to
                                    + ": " + waitingMinutes + " minutes");
                }

                totalWaitingMinutes += waitingMinutes;

                System.out.println("\nWaiting at " + current.to
                        + ": " + formatDuration(waiting));
            }
        }

        long totalJourneyMinutes =
                totalTrainMinutes + totalWaitingMinutes;

        System.out.println("\nTotal Train Duration: "
                + formatDuration(Duration.ofMinutes(totalTrainMinutes)));

        System.out.println("Total Waiting Time: "
                + formatDuration(Duration.ofMinutes(totalWaitingMinutes)));

        System.out.println("Total Journey Duration: "
                + formatDuration(Duration.ofMinutes(totalJourneyMinutes)));

        System.out.println("Journey Status: COMPLETED");

        System.out.println("=======================================");
    }

    public static void main(String[] args) {

        List<Train> trains = new ArrayList<>();

        trains.add(new Train(
                "12301",
                "Rajdhani Express",
                "Kolkata",
                "Delhi",
                "2026-12-02 08:00",
                "2026-12-02 18:00"
        ));

        trains.add(new Train(
                "12155",
                "Bhopal Express",
                "Delhi",
                "Bhopal",
                "2026-12-02 19:00",
                "2026-12-03 03:00"
        ));

        trains.add(new Train(
                "12904",
                "Golden Temple Mail",
                "Bhopal",
                "Mumbai",
                "2026-12-03 04:00",
                "2026-12-03 16:00"
        ));

        generateItinerary(
                "Utkarsh Jain",
                "Kolkata",
                "Mumbai",
                "2026-12-02",
                trains
        );
    }
}
