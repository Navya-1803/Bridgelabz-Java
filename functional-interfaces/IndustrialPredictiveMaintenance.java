
import java.time.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class IndustrialPredictiveMaintenance {

    static class Machine {
        String machineId;
        double temperature;
        double vibration;
        int operatingHours;
        LocalDate lastMaintenance;
        double loadPercentage;
        int failureCount;

        Machine(String machineId, double temperature,
                double vibration, int operatingHours,
                String lastMaintenance, double loadPercentage,
                int failureCount) {

            if (temperature < 0 || vibration < 0
                    || operatingHours < 0 || loadPercentage < 0
                    || loadPercentage > 100 || failureCount < 0) {
                throw new IllegalArgumentException("Invalid sensor values");
            }

            this.lastMaintenance = LocalDate.parse(lastMaintenance);

            if (this.lastMaintenance.isAfter(LocalDate.now())) {
                throw new IllegalArgumentException(
                        "Maintenance date cannot be in the future");
            }

            this.machineId = machineId;
            this.temperature = temperature;
            this.vibration = vibration;
            this.operatingHours = operatingHours;
            this.loadPercentage = loadPercentage;
            this.failureCount = failureCount;
        }
    }

    @FunctionalInterface
    interface MaintenanceStrategy {
        String recommend(Machine machine);
    }

    public static void main(String[] args) {

        List<Machine> machines = Arrays.asList(
                new Machine("M101", 70, 5.0, 3000,
                        "2026-10-01", 70, 1),

                new Machine("M102", 85, 8.0, 4000,
                        "2026-09-15", 80, 1),

                new Machine("M103", 90, 9.0, 6000,
                        "2026-08-20", 95, 4),

                new Machine("M104", 85, 8.0, 5500,
                        "2026-10-10", 95, 3),

                new Machine("M105", 60, 4.0, 2000,
                        "2026-11-01", 50, 0)
        );

        // Calculate health score using primitive double
        ToDoubleFunction<Machine> healthScore = m -> {

            double score = 100;

            if (m.temperature > 80) score -= 20;
            if (m.vibration > 7.0) score -= 25;
            if (m.operatingHours > 5000) score -= 15;
            if (m.loadPercentage > 90) score -= 20;
            if (m.failureCount > 2) score -= 20;

            return Math.max(0, score);
        };

        // Convert health score to an integer for emergency checking
        ToIntFunction<Machine> integerHealthScore =
                m -> (int) healthScore.applyAsDouble(m);

        // Emergency maintenance if score is below 50
        IntPredicate emergencyMaintenance =
                score -> score < 50;

        // Generate recommendation
        Function<Machine, String> recommendation = m -> {

            double score = healthScore.applyAsDouble(m);

            if (score > 75) {
                return "NORMAL";
            } else if (score >= 50) {
                return "SCHEDULED MAINTENANCE";
            } else {
                return "IMMEDIATE MAINTENANCE";
            }
        };

        // Custom maintenance strategy
        MaintenanceStrategy strategy =
                m -> recommendation.apply(m);

        // Sort machines by health score, lowest first
        List<Machine> sortedMachines =
                machines.stream()
                        .sorted(Comparator.comparingDouble(
                                healthScore::applyAsDouble))
                        .collect(Collectors.toList());

        System.out.println("========== MAINTENANCE REPORT ==========");

        sortedMachines.forEach(m -> {

            double score = healthScore.applyAsDouble(m);

            System.out.println("\nMachine: " + m.machineId);
            System.out.println("Health Score: " + score);
            System.out.println("Recommendation: "
                    + strategy.recommend(m));

            System.out.println("Emergency Maintenance: "
                    + (emergencyMaintenance.test(
                    integerHealthScore.applyAsInt(m))
                    ? "YES" : "NO"));
        });
    }
}
