
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class SmartBankingRiskClassification {

    static class Transaction {
        String transactionId;
        String accountHolder;
        double amount;
        String transactionType;
        double accountBalance;

        Transaction(String transactionId, String accountHolder,
                    double amount, String transactionType,
                    double accountBalance) {

            if (transactionId == null || transactionId.trim().isEmpty()
                    || accountHolder == null || accountHolder.trim().isEmpty()
                    || amount <= 0 || accountBalance < 0
                    || (!transactionType.equals("CREDIT")
                    && !transactionType.equals("DEBIT"))) {
                throw new IllegalArgumentException("Invalid transaction");
            }

            this.transactionId = transactionId;
            this.accountHolder = accountHolder;
            this.amount = amount;
            this.transactionType = transactionType;
            this.accountBalance = accountBalance;
        }
    }

    public static void main(String[] args) {

        List<Transaction> transactions = Arrays.asList(
                new Transaction("T101", "Amit", 5000, "DEBIT", 30000),
                new Transaction("T102", "Rahul", 65000, "DEBIT", 100000),
                new Transaction("T103", "Priya", 12000, "CREDIT", 20000),
                new Transaction("T104", "Sneha", 8000, "DEBIT", 50000),
                new Transaction("T105", "Karan", 12000, "DEBIT", 50000),
                new Transaction("T106", "Neha", 55000, "CREDIT", 100000),
                new Transaction("T107", "Rohit", 40000, "DEBIT", 30000),
                new Transaction("T108", "Anjali", 2000, "DEBIT", 10000),
                new Transaction("T109", "Vikas", 9000, "CREDIT", 15000),
                new Transaction("T110", "Meera", 75000, "DEBIT", 200000)
        );

        // Validate unique transaction IDs
        Set<String> ids = new HashSet<>();

        transactions.forEach(t -> {
            if (!ids.add(t.transactionId)) {
                throw new IllegalArgumentException(
                        "Duplicate transaction ID: " + t.transactionId);
            }
        });

        // Rule-based suspicious transaction detection
        Predicate<Transaction> suspicious = t ->
                t.amount > 50000
                        || t.amount > 0.80 * t.accountBalance
                        || (t.transactionType.equals("DEBIT")
                        && t.amount > t.accountBalance);

        // Classify transaction risk
        Function<Transaction, String> riskClassifier = t -> {
            if (t.amount < 10000) {
                return "LOW";
            } else if (t.amount <= 50000) {
                return "MEDIUM";
            } else {
                return "HIGH";
            }
        };

        // Print suspicious transaction details
        Consumer<Transaction> printTransaction = t -> {
            System.out.println("Transaction ID: " + t.transactionId);
            System.out.println("Holder: " + t.accountHolder);
            System.out.println("Amount: " + t.amount);
            System.out.println("Risk Level: "
                    + riskClassifier.apply(t));
            System.out.println("Status: SUSPICIOUS");
            System.out.println();
        };

        System.out.println("========== SUSPICIOUS TRANSACTIONS ==========");

        transactions.stream()
                .filter(suspicious)
                .forEach(printTransaction);

        System.out.println("========== NORMAL TRANSACTIONS ==========");

        transactions.stream()
                .filter(suspicious.negate())
                .forEach(t -> System.out.println(
                        t.transactionId + " - "
                                + t.accountHolder + " - "
                                + riskClassifier.apply(t) + " - NORMAL"));
    }
}
