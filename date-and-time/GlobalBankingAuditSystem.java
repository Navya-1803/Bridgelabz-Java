
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class GlobalBankingAuditSystem {

    static class Transaction {

        String transactionId;
        String customerId;
        double amount;
        LocalDateTime localDateTime;
        ZoneId zone;
        Instant instant;

        Transaction(
                String transactionId,
                String customerId,
                double amount,
                String dateTime,
                String zoneId) {

            if (transactionId == null || transactionId.trim().isEmpty()
                    || customerId == null || customerId.trim().isEmpty()
                    || amount <= 0) {
                throw new IllegalArgumentException(
                        "Invalid transaction details");
            }

            this.transactionId = transactionId;
            this.customerId = customerId;
            this.amount = amount;

            this.localDateTime = LocalDateTime.parse(dateTime);
            this.zone = ZoneId.of(zoneId);

            // Convert local date-time into a global instant
            this.instant = localDateTime.atZone(zone).toInstant();
        }
    }

    public static void generateAuditReport(
            List<Transaction> transactions,
            String displayZoneId) {

        ZoneId displayZone = ZoneId.of(displayZoneId);

        Set<String> transactionIds = new HashSet<>();

        // Validate unique transaction IDs
        for (Transaction transaction : transactions) {

            if (!transactionIds.add(transaction.transactionId)) {
                throw new IllegalArgumentException(
                        "Duplicate transaction ID: "
                                + transaction.transactionId);
            }
        }

        if (transactions.size() > 100) {
            throw new IllegalArgumentException(
                    "Maximum 100 transactions allowed");
        }

        // Sort transactions by their actual instant
        transactions.sort(
                Comparator.comparing(t -> t.instant)
        );

        DateTimeFormatter utcFormat =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        DateTimeFormatter displayFormat =
                DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");

        System.out.println("\n========== BANK AUDIT REPORT ==========");

        System.out.println("\nChronological UTC Timeline:");

        for (Transaction transaction : transactions) {

            ZonedDateTime utcTime =
                    transaction.instant.atZone(ZoneOffset.UTC);

            System.out.println(
                    transaction.transactionId + " "
                            + utcTime.format(DateTimeFormatter.ofPattern("HH:mm"))
                            + " UTC"
            );
        }

        System.out.println("\nOriginal Transaction Times:");

        for (Transaction transaction : transactions) {

            System.out.println(
                    transaction.transactionId + " : "
                            + transaction.localDateTime
                            + " " + transaction.zone
            );
        }

        System.out.println("\nClose Transaction Pairs (<= 5 minutes):");

        boolean closeFound = false;

        // Compare every possible pair
        for (int i = 0; i < transactions.size(); i++) {

            for (int j = i + 1; j < transactions.size(); j++) {

                Transaction t1 = transactions.get(i);
                Transaction t2 = transactions.get(j);

                Duration difference =
                        Duration.between(t1.instant, t2.instant);

                long seconds = difference.getSeconds();

                if (seconds <= 300) {

                    closeFound = true;

                    System.out.println(
                            t1.transactionId + " & "
                                    + t2.transactionId + " : "
                                    + seconds / 60 + " minutes"
                    );
                }
            }
        }

        if (!closeFound) {
            System.out.println("No close transactions found");
        }

        System.out.println("\nSame Instant:");

        boolean sameFound = false;

        for (int i = 0; i < transactions.size(); i++) {

            for (int j = i + 1; j < transactions.size(); j++) {

                Transaction t1 = transactions.get(i);
                Transaction t2 = transactions.get(j);

                if (t1.instant.equals(t2.instant)) {

                    sameFound = true;

                    System.out.println(
                            t1.transactionId + " & "
                                    + t2.transactionId
                    );
                }
            }
        }

        if (!sameFound) {
            System.out.println("No transactions at the same instant");
        }

        System.out.println("\nDisplay-Zone Conversion:");

        for (Transaction transaction : transactions) {

            ZonedDateTime converted =
                    transaction.instant.atZone(displayZone);

            System.out.println(
                    transaction.transactionId + " : "
                            + converted.format(displayFormat)
            );
        }

        System.out.println("Display Zone: " + displayZone);

        System.out.println("=======================================");
    }

    public static void main(String[] args) {

        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(
                "TXN101", "CUST01", 5000,
                "2026-12-02T10:00:00", "Asia/Kolkata"));

        transactions.add(new Transaction(
                "TXN102", "CUST02", 7000,
                "2026-12-02T04:35:00", "Europe/London"));

        transactions.add(new Transaction(
                "TXN103", "CUST03", 9000,
                "2026-12-02T10:08:00", "Asia/Kolkata"));

        transactions.add(new Transaction(
                "TXN104", "CUST04", 3000,
                "2026-12-02T10:05:00", "Asia/Kolkata"));

        generateAuditReport(
                transactions,
                "America/New_York"
        );
    }
}
