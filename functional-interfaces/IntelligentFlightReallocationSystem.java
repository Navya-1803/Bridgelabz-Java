
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;
import java.util.stream.*;

public class IntelligentFlightReallocationSystem {

    static final LocalDateTime CURRENT_TIME =
            LocalDateTime.of(2026, 12, 2, 7, 0);

    static class Passenger {
        final String passengerId;
        final String originalFlightId;
        final String source;
        final String destination;
        final LocalDateTime originalDeparture;
        final LocalDateTime originalArrival;
        final String ticketCategory;
        final int priority;
        final int checkedInBags;
        final int maximumDelayMinutes;
        final LocalDateTime maximumArrival;
        final boolean connectingFlight;
        final boolean cancelledWithinTwoHours;

        Passenger(String passengerId, String originalFlightId,
                  String source, String destination,
                  String originalDeparture, String originalArrival,
                  String ticketCategory, int priority,
                  int checkedInBags, int maximumDelayMinutes,
                  String maximumArrival, boolean connectingFlight,
                  boolean cancelledWithinTwoHours) {

            this.passengerId = passengerId;
            this.originalFlightId = originalFlightId;
            this.source = source;
            this.destination = destination;
            this.originalDeparture = LocalDateTime.parse(
                    originalDeparture.replace(" ", "T"));
            this.originalArrival = LocalDateTime.parse(
                    originalArrival.replace(" ", "T"));
            this.ticketCategory = ticketCategory;
            this.priority = priority;
            this.checkedInBags = checkedInBags;
            this.maximumDelayMinutes = maximumDelayMinutes;
            this.maximumArrival = LocalDateTime.parse(
                    maximumArrival.replace(" ", "T"));
            this.connectingFlight = connectingFlight;
            this.cancelledWithinTwoHours = cancelledWithinTwoHours;

            if (priority < 0 || checkedInBags < 0
                    || maximumDelayMinutes < 0) {
                throw new IllegalArgumentException(
                        "Invalid passenger details");
            }
        }
    }

    static class Flight {
        final String flightId;
        final String source;
        final String destination;
        final LocalDateTime departure;
        final LocalDateTime arrival;
        final int initialSeats;
        final int maximumBaggageCapacity;
        final String status;

        // AtomicInteger provides thread-safe seat tracking
        final AtomicInteger availableSeats;

        Flight(String flightId, String source, String destination,
               String departure, String arrival,
               int availableSeats, int baggageCapacity,
               String status) {

            this.flightId = flightId;
            this.source = source;
            this.destination = destination;

            this.departure = LocalDateTime.parse(
                    departure.replace(" ", "T"));

            this.arrival = LocalDateTime.parse(
                    arrival.replace(" ", "T"));

            if (availableSeats < 0 || baggageCapacity < 0
                    || !this.arrival.isAfter(this.departure)) {
                throw new IllegalArgumentException("Invalid flight details");
            }

            this.initialSeats = availableSeats;
            this.availableSeats = new AtomicInteger(availableSeats);
            this.maximumBaggageCapacity = baggageCapacity;
            this.status = status;
        }

        // Synchronize allocation so seat count cannot become negative
        synchronized boolean allocateSeat() {

            if (availableSeats.get() <= 0) {
                return false;
            }

            availableSeats.decrementAndGet();
            return true;
        }
    }

    static class Reallocation {
        final Passenger passenger;
        final Flight flight;
        final String reference;

        Reallocation(Passenger passenger, Flight flight,
                     String reference) {
            this.passenger = passenger;
            this.flight = flight;
            this.reference = reference;
        }
    }

    @FunctionalInterface
    interface PassengerPriorityPolicy {
        int calculateScore(Passenger passenger);
    }

    @FunctionalInterface
    interface FlightMatcher {
        boolean isSuitable(Passenger passenger, Flight flight);
    }

    public static void main(String[] args) {

        List<Passenger> passengers = Arrays.asList(

                new Passenger(
                        "P101", "AI201", "Chennai", "Delhi",
                        "2026-12-02 10:00", "2026-12-02 13:00",
                        "FIRST", 1, 2, 120,
                        "2026-12-02 17:00", true, true
                ),

                new Passenger(
                        "P105", "AI201", "Chennai", "Delhi",
                        "2026-12-02 10:00", "2026-12-02 13:00",
                        "BUSINESS", 2, 2, 180,
                        "2026-12-02 18:00", false, false
                ),

                new Passenger(
                        "P109", "AI201", "Chennai", "Delhi",
                        "2026-12-02 10:00", "2026-12-02 13:00",
                        "ECONOMY", 3, 3, 60,
                        "2026-12-02 15:00", false, false
                ),

                new Passenger(
                        "P102", "AI201", "Chennai", "Delhi",
                        "2026-12-02 10:00", "2026-12-02 13:00",
                        "BUSINESS", 2, 1, 120,
                        "2026-12-02 17:00", true, true
                ),

                new Passenger(
                        "P103", "AI201", "Chennai", "Delhi",
                        "2026-12-02 10:00", "2026-12-02 13:00",
                        "ECONOMY", 3, 1, 180,
                        "2026-12-02 18:00", false, false
                )
        );

        List<Flight> flights = new ArrayList<>(Arrays.asList(

                new Flight(
                        "AI305", "Chennai", "Delhi",
                        "2026-12-02 11:00", "2026-12-02 14:00",
                        3, 5, "ACTIVE"
                ),

                new Flight(
                        "AI310", "Chennai", "Delhi",
                        "2026-12-02 12:00", "2026-12-02 15:00",
                        2, 6, "ACTIVE"
                ),

                new Flight(
                        "AI320", "Chennai", "Delhi",
                        "2026-12-02 11:30", "2026-12-02 14:30",
                        5, 2, "ACTIVE"
                ),

                new Flight(
                        "AI201", "Chennai", "Delhi",
                        "2026-12-02 10:00", "2026-12-02 13:00",
                        10, 10, "CANCELLED"
                ),

                new Flight(
                        "AI330", "Chennai", "Delhi",
                        "2026-12-02 11:00", "2026-12-02 14:00",
                        5, 5, "DELAYED"
                )
        ));

        // STAGE 1: Calculate passenger priority
        PassengerPriorityPolicy priorityPolicy = p -> {

            int score;

            switch (p.ticketCategory) {
                case "FIRST":
                    score = 100;
                    break;

                case "BUSINESS":
                    score = 70;
                    break;

                default:
                    score = 40;
            }

            if (p.connectingFlight) {
                score += 30;
            }

            if (p.cancelledWithinTwoHours) {
                score += 20;
            }

            return score;
        };

        // Sort passengers by priority score, highest first
        List<Passenger> sortedPassengers =
                passengers.stream()
                        .sorted(Comparator.comparingInt(
                                priorityPolicy::calculateScore
                        ).reversed())
                        .collect(Collectors.toList());

        // STAGE 2: Check flight suitability
        FlightMatcher flightMatcher = (p, f) -> {

            if (!f.status.equals("ACTIVE")) {
                return false;
            }

            if (f.flightId.equals(p.originalFlightId)) {
                return false;
            }

            if (!f.source.equals(p.source)
                    || !f.destination.equals(p.destination)) {
                return false;
            }

            if (!f.departure.isAfter(CURRENT_TIME)) {
                return false;
            }

            if (f.departure.isBefore(p.originalDeparture)) {
                return false;
            }

            long delay = Duration.between(
                    p.originalDeparture, f.departure).toMinutes();

            if (delay > p.maximumDelayMinutes) {
                return false;
            }

            return !f.arrival.isAfter(p.maximumArrival);
        };

        // STAGE 3: Check seats and baggage
        BiPredicate<Passenger, Flight> seatAndBaggageCheck =
                (p, f) -> f.availableSeats.get() > 0
                        && p.checkedInBags <= f.maximumBaggageCapacity;

        // STAGE 4: Find suitable alternative flights
        Function<Passenger, List<Flight>> findAlternatives = p ->
                flights.stream()
                        .filter(f -> flightMatcher.isSuitable(p, f))
                        .filter(f -> seatAndBaggageCheck.test(p, f))
                        .collect(Collectors.toList());

        // Compare flights:
        // 1. Earliest arrival
        // 2. Earliest departure
        // 3. Highest remaining seat capacity
        Comparator<Flight> bestFlightComparator =
                Comparator.comparing((Flight f) -> f.arrival)
                        .thenComparing(f -> f.departure)
                        .thenComparing(
                                (Flight f) -> f.availableSeats.get(),
                                Comparator.reverseOrder()
                        );

        // Select the better flight from two candidates
        BinaryOperator<Flight> chooseBestFlight =
                (f1, f2) ->
                        bestFlightComparator.compare(f1, f2) <= 0
                                ? f1 : f2;

        // Generate unique allocation references
        AtomicInteger referenceCounter = new AtomicInteger(1000);

        Supplier<String> referenceGenerator =
                () -> "RE-" + referenceCounter.incrementAndGet();

        // Prevent duplicate passenger assignments
        Set<String> assignedPassengers =
                ConcurrentHashMap.newKeySet();

        // STAGE 5: Allocate a seat
        BiFunction<Passenger, Flight, Optional<Reallocation>> allocate =
                (p, f) -> {

                    // Only one assignment per passenger
                    if (!assignedPassengers.add(p.passengerId)) {
                        return Optional.empty();
                    }

                    // Atomic and synchronized seat allocation
                    if (!f.allocateSeat()) {
                        assignedPassengers.remove(p.passengerId);
                        return Optional.empty();
                    }

                    return Optional.of(
                            new Reallocation(
                                    p, f, referenceGenerator.get()
                            )
                    );
                };

        // Process passengers in priority order
        List<Reallocation> successful = new ArrayList<>();
        List<Passenger> manualAssistance = new ArrayList<>();

        System.out.println("========== FLIGHT DISRUPTION REPORT ==========");

        for (Passenger passenger : sortedPassengers) {

            List<Flight> alternatives =
                    findAlternatives.apply(passenger);

            // Select the best available flight
            Optional<Flight> bestFlight = alternatives.stream()
                    .reduce(chooseBestFlight);

            Optional<Reallocation> result =
                    bestFlight.flatMap(
                            flight -> allocate.apply(passenger, flight));

            int score = priorityPolicy.calculateScore(passenger);

            System.out.println("\nPassenger: " + passenger.passengerId);
            System.out.println("Original Flight: "
                    + passenger.originalFlightId);
            System.out.println("Priority Score: " + score);

            if (result.isPresent()) {

                Reallocation allocation = result.get();

                successful.add(allocation);

                System.out.println("Alternative Flight: "
                        + allocation.flight.flightId);

                System.out.println("Status: REALLOCATED");
                System.out.println("Reference: "
                        + allocation.reference);

            } else {

                manualAssistance.add(passenger);

                System.out.println("Alternative Flight: NOT AVAILABLE");
                System.out.println("Status: MANUAL ASSISTANCE REQUIRED");
            }
        }

        // STAGE 6: Flight-wise allocation summary
        Map<String, Long> allocationCounts =
                successful.stream()
                        .collect(Collectors.groupingBy(
                                r -> r.flight.flightId,
                                LinkedHashMap::new,
                                Collectors.counting()
                        ));

        System.out.println("\n========== FLIGHT CAPACITY SUMMARY ==========");

        flights.stream()
                .filter(f -> allocationCounts.containsKey(f.flightId))
                .forEach(f -> {

                    System.out.println("\nFlight " + f.flightId);

                    System.out.println("Initially Available Seats: "
                            + f.initialSeats);

                    System.out.println("Allocated Passengers: "
                            + allocationCounts.get(f.flightId));

                    System.out.println("Remaining Seats: "
                            + f.availableSeats.get());
                });

        System.out.println("\nTotal Passengers: " + passengers.size());

        System.out.println("Successfully Reallocated: "
                + successful.size());

        System.out.println("Manual Assistance Required: "
                + manualAssistance.size());

        System.out.println("==============================================");
    }
}
