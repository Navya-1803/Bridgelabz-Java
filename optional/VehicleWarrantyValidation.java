
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class VehicleWarrantyValidation {

    static class Warranty {
        int durationYears;
        long maximumCoveredKm;
        String type;

        Warranty(int durationYears, long maximumCoveredKm,
                 String type) {

            if (durationYears <= 0 || maximumCoveredKm < 0) {
                throw new IllegalArgumentException(
                        "Invalid warranty details");
            }

            this.durationYears = durationYears;
            this.maximumCoveredKm = maximumCoveredKm;
            this.type = type;
        }
    }

    static class Vehicle {
        String vehicleId;
        String ownerName;
        LocalDate purchaseDate;
        OptionalLong odometer;
        Warranty warranty;
        List<String> serviceHistory;

        Vehicle(String vehicleId, String ownerName,
                String purchaseDate, long odometer,
                Warranty warranty, List<String> serviceHistory) {

            this.purchaseDate = LocalDate.parse(purchaseDate);

            if (this.purchaseDate.isAfter(LocalDate.now())
                    || odometer < 0) {
                throw new IllegalArgumentException(
                        "Invalid vehicle details");
            }

            this.vehicleId = vehicleId;
            this.ownerName = ownerName;
            this.odometer = OptionalLong.of(odometer);
            this.warranty = warranty;
            this.serviceHistory = serviceHistory;
        }
    }

    static class VehicleNotFoundException
            extends RuntimeException {

        VehicleNotFoundException(String message) {
            super(message);
        }
    }

    static class VehicleRepository {

        private final Map<String, Vehicle> vehicles =
                new HashMap<>();

        void addVehicle(Vehicle vehicle) {
            vehicles.put(vehicle.vehicleId, vehicle);
        }

        Optional<Vehicle> findByVehicleId(String vehicleId) {
            return Optional.ofNullable(vehicles.get(vehicleId));
        }
    }

    public static void main(String[] args) {

        LocalDate evaluationDate =
                LocalDate.of(2026, 12, 2);

        VehicleRepository repository = new VehicleRepository();

        repository.addVehicle(new Vehicle(
                "V101", "Rahul", "2024-01-10", 15000,
                new Warranty(3, 50000, "STANDARD"),
                Arrays.asList("Service 1", "Service 2")));

        repository.addVehicle(new Vehicle(
                "V102", "Priya", "2021-05-20", 70000,
                new Warranty(3, 60000, "STANDARD"),
                Collections.emptyList()));

        repository.addVehicle(new Vehicle(
                "V103", "Arjun", "2025-03-15", 8000,
                null, Collections.emptyList()));

        repository.addVehicle(new Vehicle(
                "V104", "Sneha", "2025-06-01", 20000,
                new Warranty(2, 40000, "EXTENDED"),
                Collections.emptyList()));

        List<String> vehicleIds =
                Arrays.asList("V101", "V102", "V103", "V104");

        System.out.println("========== WARRANTY VALIDATION ==========");

        for (String id : vehicleIds) {

            Optional<Vehicle> optionalVehicle =
                    repository.findByVehicleId(id);

            if (!optionalVehicle.isPresent()) {
                System.out.println("Vehicle not found: " + id);
                continue;
            }

            Vehicle vehicle = optionalVehicle.get();

            System.out.println("\nVehicle: " + vehicle.vehicleId);

            // flatMap retrieves an optional warranty
            Optional<Warranty> warranty =
                    optionalVehicle.flatMap(v ->
                            Optional.ofNullable(v.warranty));

            if (!warranty.isPresent()) {
                System.out.println(
                        "Warranty Status: DETAILS UNAVAILABLE");

                System.out.println(
                        "Reason: Warranty information not found.");
                continue;
            }

            Warranty details = warranty.get();

            LocalDate expiryDate = vehicle.purchaseDate
                    .plusYears(details.durationYears);

            Optional<Vehicle> coveredVehicle =
                    optionalVehicle.filter(v ->
                            !evaluationDate.isAfter(expiryDate)
                                    && v.odometer.isPresent()
                                    && v.odometer.getAsLong()
                                    <= details.maximumCoveredKm);

            if (coveredVehicle.isPresent()) {

                Period remaining =
                        Period.between(evaluationDate, expiryDate);

                long years = remaining.getYears();
                long months = remaining.getMonths();

                System.out.println("Warranty Status: ACTIVE");

                System.out.println("Remaining Time: "
                        + years + " Year, "
                        + months + " Month");

                System.out.println("Coverage: "
                        + vehicle.odometer.getAsLong()
                        + " / " + details.maximumCoveredKm + " KM");

            } else {

                System.out.println("Warranty Status: EXPIRED");

                if (evaluationDate.isAfter(expiryDate)) {
                    System.out.println(
                            "Reason: Warranty duration exceeded.");
                } else {
                    System.out.println(
                            "Reason: Maximum covered kilometres exceeded.");
                }
            }
        }
    }
}
