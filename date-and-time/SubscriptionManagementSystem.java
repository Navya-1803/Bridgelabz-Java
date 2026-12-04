
import java.time.*;
import java.time.format.DateTimeFormatter;

public class SubscriptionManagementSystem {

    public static LocalDate calculateExpiry(
            LocalDate startDate, String plan) {

        switch (plan) {
            case "MONTHLY":
                return startDate.plusMonths(1);

            case "QUARTERLY":
                return startDate.plusMonths(3);

            case "YEARLY":
                return startDate.plusYears(1);

            default:
                throw new IllegalArgumentException("Invalid subscription plan");
        }
    }

    public static void generateReport(
            String customerId,
            String customerName,
            String startInput,
            String plan,
            LocalDate currentDate) {

        if (!plan.equals("MONTHLY")
                && !plan.equals("QUARTERLY")
                && !plan.equals("YEARLY")) {
            throw new IllegalArgumentException("Invalid plan");
        }

        LocalDate startDate = LocalDate.parse(startInput);

        if (startDate.isAfter(currentDate)) {
            throw new IllegalArgumentException("Invalid start date");
        }

        LocalDate expiryDate =
                calculateExpiry(startDate, plan);

        long remainingDays =
                ChronoUnit.DAYS.between(currentDate, expiryDate);

        String status;

        if (currentDate.isAfter(expiryDate)) {
            status = "EXPIRED";
        } else if (remainingDays <= 7) {
            status = "EXPIRING SOON";
        } else {
            status = "ACTIVE";
        }

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMMM yyyy");

        System.out.println("\n========== SUBSCRIPTION REPORT ==========");

        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Plan: " + plan);
        System.out.println("Start Date: "
                + startDate.format(formatter));
        System.out.println("Expiry Date: "
                + expiryDate.format(formatter));
        System.out.println("Current Date: "
                + currentDate.format(formatter));

        System.out.println("Remaining Days: "
                + Math.max(0, remainingDays));

        System.out.println("Subscription Status: " + status);

        System.out.println("Next Renewal Date: "
                + expiryDate.format(formatter));

        System.out.println("=========================================");
    }

    // Renewal begins the day after expiry if still valid.
    // Otherwise, it begins on the renewal date.
    public static LocalDate renewSubscription(
            LocalDate oldExpiry,
            String plan,
            LocalDate renewalDate) {

        LocalDate newStartDate;

        if (!renewalDate.isAfter(oldExpiry)) {
            newStartDate = oldExpiry.plusDays(1);
        } else {
            newStartDate = renewalDate;
        }

        return calculateExpiry(newStartDate, plan);
    }

    public static void main(String[] args) {

        LocalDate currentDate = LocalDate.of(2026, 12, 2);

        generateReport(
                "CUST101",
                "Aman Verma",
                "2026-11-28",
                "MONTHLY",
                currentDate
        );

        LocalDate oldExpiry =
                calculateExpiry(
                        LocalDate.of(2026, 11, 28),
                        "MONTHLY"
                );

        LocalDate renewedExpiry =
                renewSubscription(
                        oldExpiry,
                        "MONTHLY",
                        currentDate
                );

        System.out.println("\nRenewed Subscription Expiry: "
                + renewedExpiry);
    }
}
