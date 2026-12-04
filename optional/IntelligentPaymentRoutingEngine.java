
import java.math.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;
import java.util.stream.*;

public class IntelligentPaymentRoutingEngine {

    static class PaymentInstrument {
        String instrumentId;
        String type;
        BigDecimal balance;
        LocalDate expiryDate;
        boolean verified;
        BigDecimal transactionLimit;

        PaymentInstrument(String instrumentId, String type,
                          double balance, String expiryDate,
                          boolean verified, double transactionLimit) {

            if (balance < 0 || transactionLimit <= 0) {
                throw new IllegalArgumentException(
                        "Invalid payment instrument");
            }

            this.instrumentId = instrumentId;
            this.type = type;
            this.balance = BigDecimal.valueOf(balance);
            this.expiryDate = LocalDate.parse(expiryDate);
            this.verified = verified;
            this.transactionLimit =
                    BigDecimal.valueOf(transactionLimit);
        }

        boolean isValid(BigDecimal amount) {
            return verified
                    && expiryDate.isAfter(LocalDate.now())
                    && balance.compareTo(amount) >= 0
                    && transactionLimit.compareTo(amount) >= 0;
        }
    }

    static class Customer {
        String customerId;
        String name;
        Optional<PaymentInstrument> primary;
        Optional<PaymentInstrument> secondary;
        Optional<PaymentInstrument> wallet;

        Customer(String customerId, String name,
                 PaymentInstrument primary,
                 PaymentInstrument secondary,
                 PaymentInstrument wallet) {

            this.customerId = customerId;
            this.name = name;
            this.primary = Optional.ofNullable(primary);
            this.secondary = Optional.ofNullable(secondary);
            this.wallet = Optional.ofNullable(wallet);
        }
    }

    static class Provider {
        String providerId;
        String name;
        Set<String> supportedTypes;
        BigDecimal transactionLimit;
        String status;
        OptionalDouble successRate;

        Provider(String providerId, String name,
                 Set<String> supportedTypes,
                 double transactionLimit, String status,
                 double successRate) {

            this.providerId = providerId;
            this.name = name;
            this.supportedTypes = supportedTypes;
            this.transactionLimit =
                    BigDecimal.valueOf(transactionLimit);
            this.status = status;
            this.successRate = OptionalDouble.of(successRate);
        }
    }

    static class PaymentRequest {
        String transactionId;
        Customer customer;
        BigDecimal amount;

        PaymentRequest(String transactionId,
                       Customer customer, double amount) {

            if (amount <= 0) {
                throw new IllegalArgumentException(
                        "Payment amount must be positive");
            }

            this.transactionId = transactionId;
            this.customer = customer;
            this.amount = BigDecimal.valueOf(amount);
        }
    }

    static class PaymentReceipt {
        String transactionId;
        String providerName;
        String instrumentId;
        BigDecimal amount;

        PaymentReceipt(String transactionId,
                       String providerName,
                       String instrumentId,
                       BigDecimal amount) {

            this.transactionId = transactionId;
            this.providerName = providerName;
            this.instrumentId = instrumentId;
            this.amount = amount;
        }
    }

    static class PaymentResult {
        String transactionId;
        String customerName;
        String status;
        String reason;
        String instrumentId;
        String providerName;
        boolean fallbackUsed;
        PaymentReceipt receipt;

        PaymentResult(String transactionId, String customerName,
                      String status, String reason,
                      String instrumentId, String providerName,
                      boolean fallbackUsed, PaymentReceipt receipt) {

            this.transactionId = transactionId;
            this.customerName = customerName;
            this.status = status;
            this.reason = reason;
            this.instrumentId = instrumentId;
            this.providerName = providerName;
            this.fallbackUsed = fallbackUsed;
            this.receipt = receipt;
        }
    }

    static class PaymentInstrumentResolver {

        // Resolve primary, then secondary, then wallet lazily
        Optional<PaymentInstrument> resolve(
                Customer customer, BigDecimal amount) {

            return customer.primary
                    .filter(i -> i.isValid(amount))
                    .map(Optional::of)
                    .orElseGet(() ->
                            customer.secondary
                                    .filter(i -> i.isValid(amount))
                                    .map(Optional::of)
                                    .orElseGet(() ->
                                            customer.wallet
                                                    .filter(i ->
                                                            i.isValid(amount))));
        }
    }

    static class PaymentProcessor {

        private final List<Provider> providers;
        private final Set<String> processedTransactions =
                new HashSet<>();

        PaymentProcessor(List<Provider> providers) {
            this.providers = providers;
        }

        Optional<Provider> findBestProvider(
                PaymentInstrument instrument,
                BigDecimal amount,
                Set<String> attemptedProviders) {

            return providers.stream()
                    .filter(p -> p.status.equals("ACTIVE"))
                    .filter(p ->
                            p.supportedTypes.contains(instrument.type))
                    .filter(p ->
                            p.transactionLimit.compareTo(amount) >= 0)
                    .filter(p ->
                            !attemptedProviders.contains(p.providerId))
                    .max(Comparator.comparingDouble(
                            p -> p.successRate.orElse(0)));
        }

        Optional<PaymentReceipt> process(
                PaymentRequest request,
                PaymentInstrument instrument,
                Provider provider) {

            // A transaction that already succeeded must never be retried
            if (processedTransactions.contains(request.transactionId)) {
                return Optional.empty();
            }

            // Simulate provider processing:
            // PayFast fails, SecurePay succeeds.
            boolean success =
                    !provider.providerId.equals("PG101");

            if (!success) {
                return Optional.empty();
            }

            processedTransactions.add(request.transactionId);

            return Optional.of(new PaymentReceipt(
                    request.transactionId,
                    provider.name,
                    instrument.instrumentId,
                    request.amount
            ));
        }
    }

    public static void main(String[] args) {

        LocalDate today = LocalDate.now();

        PaymentInstrument card101 = new PaymentInstrument(
                "Card101", "CARD", 50000,
                today.minusDays(1).toString(),
                true, 20000);

        PaymentInstrument card102 = new PaymentInstrument(
                "Card102", "CARD", 50000,
                today.plusYears(2).toString(),
                true, 20000);

        PaymentInstrument card201 = new PaymentInstrument(
                "Card201", "CARD", 2000,
                today.plusYears(2).toString(),
                true, 20000);

        PaymentInstrument wallet101 = new PaymentInstrument(
                "Wallet101", "WALLET", 10000,
                today.plusYears(5).toString(),
                true, 10000);

        PaymentInstrument wallet201 = new PaymentInstrument(
                "Wallet201", "WALLET", 10000,
                today.plusYears(5).toString(),
                true, 10000);

        Customer rahul = new Customer(
                "C101", "Rahul", card101, card102, wallet101);

        Customer priya = new Customer(
                "C102", "Priya", card201, null, wallet201);

        Customer arjun = new Customer(
                "C103", "Arjun", null, null, null);

        List<Provider> providers = Arrays.asList(

                new Provider("PG101", "PayFast",
                        new HashSet<>(Arrays.asList("CARD", "WALLET")),
                        20000, "ACTIVE", 95),

                new Provider("PG102", "SecurePay",
                        new HashSet<>(Arrays.asList("CARD", "WALLET")),
                        10000, "ACTIVE", 98),

                new Provider("PG103", "QuickMoney",
                        new HashSet<>(Arrays.asList("CARD", "WALLET")),
                        50000, "INACTIVE", 99)
        );

        List<PaymentRequest> requests = Arrays.asList(
                new PaymentRequest("T101", rahul, 15000),
                new PaymentRequest("T102", priya, 5000),
                new PaymentRequest("T103", arjun, 2000)
        );

        // Reject duplicate transaction IDs
        Set<String> transactionIds = new HashSet<>();

        requests.forEach(r -> {
            if (!transactionIds.add(r.transactionId)) {
                throw new IllegalArgumentException(
                        "Duplicate transaction ID");
            }
        });

        PaymentInstrumentResolver resolver =
                new PaymentInstrumentResolver();

        PaymentProcessor processor =
                new PaymentProcessor(providers);

        List<PaymentResult> results = new ArrayList<>();

        System.out.println("========== PAYMENT ROUTING REPORT ==========");

        for (PaymentRequest request : requests) {

            Customer customer = request.customer;

            System.out.println("\nTransaction: "
                    + request.transactionId);

            System.out.println("Customer: " + customer.name);

            // Show why primary instrument could not be used
            customer.primary.ifPresent(primary -> {
                System.out.println("Primary Instrument: "
                        + primary.instrumentId);

                if (!primary.verified) {
                    System.out.println("Status: REJECTED");
                    System.out.println("Reason: Instrument not verified");
                } else if (!primary.expiryDate.isAfter(today)) {
                    System.out.println("Status: REJECTED");
                    System.out.println("Reason: Primary instrument expired");
                } else if (primary.balance.compareTo(
                        request.amount) < 0) {
                    System.out.println("Status: INSUFFICIENT BALANCE");
                }
            });

            // Resolve a valid instrument
            Optional<PaymentInstrument> selected =
                    resolver.resolve(customer, request.amount);

            if (!selected.isPresent()) {

                System.out.println("Payment Status: FAILED");
                System.out.println(
                        "Reason: No valid payment instrument found");

                results.add(new PaymentResult(
                        request.transactionId, customer.name,
                        "FAILED", "No valid payment instrument",
                        null, null, false, null));

                continue;
            }

            PaymentInstrument instrument = selected.get();

            boolean fallbackUsed =
                    !customer.primary
                            .map(i -> i.instrumentId)
                            .orElse("")
                            .equals(instrument.instrumentId);

            if (fallbackUsed) {
                System.out.println("Fallback Instrument: "
                        + instrument.instrumentId);
            }

            // Try eligible providers in descending success-rate order
            Set<String> attemptedProviders = new HashSet<>();

            Optional<PaymentReceipt> receipt = Optional.empty();
            Provider selectedProvider = null;

            while (true) {

                Optional<Provider> provider =
                        processor.findBestProvider(
                                instrument,
                                request.amount,
                                attemptedProviders);

                if (!provider.isPresent()) {
                    break;
                }

                selectedProvider = provider.get();
                attemptedProviders.add(selectedProvider.providerId);

                receipt = processor.process(
                        request, instrument, selectedProvider);

                if (receipt.isPresent()) {
                    break;
                }
            }

            if (receipt.isPresent()) {

                PaymentReceipt successfulReceipt = receipt.get();

                System.out.println("Selected Provider: "
                        + successfulReceipt.providerName);

                System.out.println("Payment Status: SUCCESS");

                System.out.println("Amount: "
                        + successfulReceipt.amount);

                System.out.println("Recovery: "
                        + (fallbackUsed
                        ? "FALLBACK INSTRUMENT USED"
                        : "PRIMARY INSTRUMENT USED"));

                results.add(new PaymentResult(
                        request.transactionId, customer.name,
                        "SUCCESS", "",
                        instrument.instrumentId,
                        successfulReceipt.providerName,
                        fallbackUsed, successfulReceipt));

            } else {

                System.out.println("Payment Status: FAILED");
                System.out.println("Reason: All eligible providers failed");

                results.add(new PaymentResult(
                        request.transactionId, customer.name,
                        "FAILED", "All eligible providers failed",
                        instrument.instrumentId, null,
                        fallbackUsed, null));
            }
        }

        // Recovery analytics
        long successful = results.stream()
                .filter(r -> r.status.equals("SUCCESS"))
                .count();

        long failed = results.size() - successful;

        long fallbackCount = results.stream()
                .filter(r -> r.fallbackUsed)
                .count();

        BigDecimal totalValue = results.stream()
                .filter(r -> r.receipt != null)
                .map(r -> r.receipt.amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("\n========== SUMMARY ==========");

        System.out.println("Total Transactions: " + results.size());
        System.out.println("Successful: " + successful);
        System.out.println("Failed: " + failed);
        System.out.println("Fallback Instrument Usage: " + fallbackCount);
        System.out.println("Total Transaction Value: " + totalValue);

        System.out.println("\nProvider-wise Results:");

        providers.forEach(provider -> {

            long attempts = results.stream()
                    .filter(r -> provider.name.equals(r.providerName))
                    .count();

            if (attempts > 0) {
                System.out.println(provider.name
                        + " - Successful Transactions: " + attempts);
            }
        });
    }
}
