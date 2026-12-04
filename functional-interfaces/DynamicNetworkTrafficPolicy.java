
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class DynamicNetworkTrafficPolicy {

    static class Subscriber {
        String subscriberId;
        String plan;
        double requestedBandwidth;
        double currentUsage;
        double congestion;
        int priority;

        Subscriber(String subscriberId, String plan,
                   double requestedBandwidth, double currentUsage,
                   double congestion, int priority) {

            if (requestedBandwidth <= 0 || currentUsage < 0
                    || congestion < 0 || congestion > 100) {
                throw new IllegalArgumentException(
                        "Invalid subscriber details");
            }

            this.subscriberId = subscriberId;
            this.plan = plan;
            this.requestedBandwidth = requestedBandwidth;
            this.currentUsage = currentUsage;
            this.congestion = congestion;
            this.priority = priority;
        }
    }

    @FunctionalInterface
    interface BandwidthPolicy {
        double allocate(Subscriber subscriber);
    }

    public static void main(String[] args) {

        List<Subscriber> subscribers = Arrays.asList(
                new Subscriber("S101", "PREMIUM", 80, 50, 40, 2),
                new Subscriber("S102", "ENTERPRISE", 300, 150, 75, 1),
                new Subscriber("S103", "BASIC", 15, 10, 20, 3),
                new Subscriber("S104", "PREMIUM", 120, 80, 65, 2),
                new Subscriber("S105", "BASIC", 25, 18, 40, 3)
        );

        // Get maximum bandwidth allowed by the plan
        Function<Subscriber, Double> planLimit = s -> {
            switch (s.plan) {
                case "BASIC": return 20.0;
                case "PREMIUM": return 100.0;
                case "ENTERPRISE": return 500.0;
                default:
                    throw new IllegalArgumentException("Invalid plan");
            }
        };

        // Calculate available bandwidth after congestion
        BiFunction<Double, Double, Double> availableBandwidth =
                (requested, congestion) -> {

                    double reduction;

                    if (congestion < 30) {
                        reduction = 0;
                    } else if (congestion <= 60) {
                        reduction = 0.20;
                    } else {
                        reduction = 0.50;
                    }

                    return requested * (1 - reduction);
                };

        // Select the minimum of two bandwidth values
        BinaryOperator<Double> minimum =
                (a, b) -> Math.min(a, b);

        // Construct allocation pipeline
        Function<Subscriber, Double> allocationPipeline =
                s -> minimum.apply(
                        minimum.apply(
                                s.requestedBandwidth,
                                planLimit.apply(s)),
                        availableBandwidth.apply(
                                s.requestedBandwidth,
                                s.congestion)
                );

        // Custom bandwidth policy
        BandwidthPolicy policy =
                s -> Math.max(0, allocationPipeline.apply(s));

        // Identify subscribers using more than their allocation
        Predicate<Subscriber> exceedsAllocation = s ->
                s.currentUsage > policy.allocate(s);

        // During severe congestion, enterprise subscribers are processed first
        List<Subscriber> orderedSubscribers =
                subscribers.stream()
                        .sorted(Comparator.comparingInt(s ->
                                s.congestion > 60
                                        && s.plan.equals("ENTERPRISE") ? 0 : 1))
                        .collect(Collectors.toList());

        System.out.println("========== BANDWIDTH REPORT ==========");

        orderedSubscribers.forEach(s -> {

            double allocated = policy.allocate(s);

            System.out.println("\nSubscriber: " + s.subscriberId);
            System.out.println("Plan: " + s.plan);
            System.out.println("Requested: "
                    + s.requestedBandwidth + " Mbps");
            System.out.println("Allocated: "
                    + allocated + " Mbps");

            System.out.println("Status: "
                    + (exceedsAllocation.test(s)
                    ? "EXCEEDS LIMIT" : "WITHIN LIMIT"));
        });
    }
}
