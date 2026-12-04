
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class DeliveryAssignmentSystem {

    static class Delivery {
        String deliveryId;
        String destination;
        double distance;
        double weight;
        String priority;
        double baseCharge;

        Delivery(String deliveryId, String destination,
                 double distance, double weight,
                 String priority, double baseCharge) {

            if (distance <= 0 || weight < 0 || baseCharge < 0) {
                throw new IllegalArgumentException("Invalid delivery details");
            }

            this.deliveryId = deliveryId;
            this.destination = destination;
            this.distance = distance;
            this.weight = weight;
            this.priority = priority;
            this.baseCharge = baseCharge;
        }
    }

    public static void main(String[] args) {

        List<Delivery> deliveries = new ArrayList<>(Arrays.asList(
                new Delivery("D101", "Chennai", 20, 8,
                        "STANDARD", 120),

                new Delivery("D102", "Bangalore", 12, 7,
                        "EXPRESS", 120),

                new Delivery("D103", "Vellore", 8, 3,
                        "STANDARD", 100),

                new Delivery("D104", "Kanchipuram", 5, 2,
                        "EXPRESS", 150),

                new Delivery("D105", "Hyderabad", 25, 10,
                        "STANDARD", 200)
        ));

        // Identify express deliveries
        Predicate<Delivery> isExpress =
                d -> d.priority.equals("EXPRESS");

        // Check free-delivery eligibility
        Predicate<Delivery> isFreeDelivery =
                d -> d.distance < 10 && d.weight < 5;

        // Calculate delivery charge
        Function<Delivery, Double> calculateCharge = d -> {
            if (isFreeDelivery.test(d)) {
                return 0.0;
            }

            return isExpress.test(d)
                    ? d.baseCharge * 1.5
                    : d.baseCharge;
        };

        // Express first, then shortest distance
        Comparator<Delivery> deliveryComparator =
                Comparator.comparing(
                        (Delivery d) -> !isExpress.test(d)
                ).thenComparingDouble(d -> d.distance);

        // Supplier generates a dispatch reference
        Supplier<String> dispatchReference =
                () -> "DSP-" + UUID.randomUUID()
                        .toString().substring(0, 4).toUpperCase();

        // Sort a copy to preserve the original list
        List<Delivery> sortedDeliveries =
                deliveries.stream()
                        .sorted(deliveryComparator)
                        .collect(Collectors.toList());

        System.out.println("========== DELIVERY ASSIGNMENT ==========");

        sortedDeliveries.forEach(d -> {

            double charge = calculateCharge.apply(d);

            System.out.println(
                    d.deliveryId + " - "
                            + d.priority + " - "
                            + d.distance + " KM - "
                            + (charge == 0 ? "FREE" : charge)
            );
        });

        System.out.println("\nDispatch Reference: "
                + dispatchReference.get());
    }
}
