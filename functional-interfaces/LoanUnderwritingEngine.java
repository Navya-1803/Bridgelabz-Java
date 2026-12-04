
import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class LoanUnderwritingEngine {

    static class LoanApplication {
        final String applicationId;
        final String customerId;
        final BigDecimal monthlyIncome;
        final BigDecimal existingEMI;
        final BigDecimal requestedAmount;
        final int creditScore;
        final String employmentType;
        final int employmentMonths;
        final int previousDefaults;
        final int tenureMonths;

        LoanApplication(String applicationId, String customerId,
                        double monthlyIncome, double existingEMI,
                        double requestedAmount, int creditScore,
                        String employmentType, int employmentMonths,
                        int previousDefaults, int tenureMonths) {

            if (monthlyIncome <= 0 || existingEMI < 0
                    || requestedAmount <= 0
                    || employmentMonths < 0
                    || previousDefaults < 0 || tenureMonths <= 0) {
                throw new IllegalArgumentException(
                        "Invalid loan application");
            }

            this.applicationId = applicationId;
            this.customerId = customerId;
            this.monthlyIncome = BigDecimal.valueOf(monthlyIncome);
            this.existingEMI = BigDecimal.valueOf(existingEMI);
            this.requestedAmount = BigDecimal.valueOf(requestedAmount);
            this.creditScore = creditScore;
            this.employmentType = employmentType;
            this.employmentMonths = employmentMonths;
            this.previousDefaults = previousDefaults;
            this.tenureMonths = tenureMonths;
        }
    }

    static class LoanDecision {
        final LoanApplication application;
        final double dti;
        final BigDecimal sanctionedAmount;
        final double interestRate;
        final String decision;

        LoanDecision(LoanApplication application, double dti,
                     BigDecimal sanctionedAmount,
                     double interestRate, String decision) {

            this.application = application;
            this.dti = dti;
            this.sanctionedAmount = sanctionedAmount;
            this.interestRate = interestRate;
            this.decision = decision;
        }
    }

    @FunctionalInterface
    interface LoanEligibility {
        boolean isEligible(LoanApplication application);
    }

    private static BigDecimal roundMoney(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP);
    }

    public static void main(String[] args) {

        List<LoanApplication> applications = new ArrayList<>();

        // First three records are illustrative examples
        applications.add(new LoanApplication(
                "L101", "C501", 100000, 25000,
                800000, 780, "SALARIED", 36, 0, 120));

        applications.add(new LoanApplication(
                "L102", "C502", 50000, 26000,
                600000, 720, "SALARIED", 24, 0, 120));

        applications.add(new LoanApplication(
                "L103", "C503", 30000, 5000,
                300000, 590, "SELF_EMPLOYED", 18, 0, 60));

        // Generate additional records to meet the 100-application requirement
        for (int i = 4; i <= 100; i++) {
            applications.add(new LoanApplication(
                    "L" + i,
                    "C" + (500 + i),
                    40000 + (i * 100),
                    8000,
                    300000 + (i * 1000),
                    650 + (i % 200),
                    "SALARIED",
                    24,
                    i % 3 == 0 ? 2 : 0,
                    60
            ));
        }

        // Validate unique application IDs
        Set<String> applicationIds = new HashSet<>();

        applications.forEach(a -> {
            if (!applicationIds.add(a.applicationId)) {
                throw new IllegalArgumentException(
                        "Duplicate application ID: " + a.applicationId);
            }
        });

        // STAGE 1: Eligibility
        LoanEligibility eligibility = a ->
                a.monthlyIncome.compareTo(
                        BigDecimal.valueOf(25000)) >= 0
                        && a.creditScore >= 650
                        && a.employmentMonths >= 12
                        && a.previousDefaults <= 1;

        // STAGE 2: Debt-to-income ratio
        ToDoubleFunction<LoanApplication> calculateDTI =
                a -> a.existingEMI
                        .divide(a.monthlyIncome, 6, RoundingMode.HALF_UP)
                        .multiply(BigDecimal.valueOf(100))
                        .doubleValue();

        Predicate<LoanApplication> highDTI =
                a -> calculateDTI.applyAsDouble(a) > 40;

        // STAGE 3: Maximum loan amount
        BiFunction<LoanApplication, Double, BigDecimal> calculateLoan =
                (a, dti) -> {

                    int multiplier;

                    if (a.creditScore >= 750) {
                        multiplier = 5;
                    } else if (a.creditScore >= 700) {
                        multiplier = 4;
                    } else {
                        multiplier = 3;
                    }

                    BigDecimal maximum =
                            a.monthlyIncome.multiply(
                                    BigDecimal.valueOf(multiplier));

                    BigDecimal existingEMITotal =
                            a.existingEMI.multiply(
                                    BigDecimal.valueOf(a.tenureMonths));

                    BigDecimal available =
                            maximum.subtract(existingEMITotal);

                    if (available.compareTo(BigDecimal.ZERO) < 0) {
                        available = BigDecimal.ZERO;
                    }

                    // Sanctioned amount cannot exceed requested amount
                    return roundMoney(
                            available.min(a.requestedAmount));
                };

        // STAGE 4: Calculate interest rate
        Function<LoanApplication, Double> calculateInterest =
                a -> {

                    double rate;

                    if (a.creditScore >= 800) {
                        rate = 8;
                    } else if (a.creditScore >= 750) {
                        rate = 9;
                    } else if (a.creditScore >= 700) {
                        rate = 11;
                    } else {
                        rate = 13;
                    }

                    if (highDTI.test(a)) {
                        rate += 2;
                    }

                    return rate;
                };

        // STAGE 5: Apply final approval policy
        UnaryOperator<LoanDecision> approvalPolicy = d -> {

            if (d.decision.equals("REJECTED")) {
                return d;
            }

            String status;

            if (d.dti > 40) {
                status = "MANUAL REVIEW";
            } else if (d.sanctionedAmount.compareTo(
                    BigDecimal.ZERO) > 0) {
                status = "APPROVED";
            } else {
                status = "REJECTED";
            }

            return new LoanDecision(
                    d.application, d.dti,
                    d.sanctionedAmount,
                    d.interestRate, status
            );
        };

        // Process each application through independent stages
        List<LoanDecision> decisions = applications.stream()
                .map(a -> {

                    // Rejected applicants never enter sanctioning stage
                    if (!eligibility.isEligible(a)) {
                        return new LoanDecision(
                                a, calculateDTI.applyAsDouble(a),
                                BigDecimal.ZERO, 0, "REJECTED");
                    }

                    double dti = calculateDTI.applyAsDouble(a);

                    BigDecimal sanctioned =
                            calculateLoan.apply(a, dti);

                    double interest =
                            calculateInterest.apply(a);

                    LoanDecision initial = new LoanDecision(
                            a, dti, sanctioned, interest, "PENDING");

                    return approvalPolicy.apply(initial);
                })
                .collect(Collectors.toList());

        // Display the first three sample applications
        System.out.println("========== LOAN UNDERWRITING REPORT ==========");

        decisions.stream()
                .limit(3)
                .forEach(d -> {

                    System.out.println("\nApplication ID: "
                            + d.application.applicationId);

                    System.out.println("Customer ID: "
                            + d.application.customerId);

                    System.out.printf("DTI: %.2f%%%n", d.dti);

                    System.out.println("Credit Score: "
                            + d.application.creditScore);

                    if (!d.decision.equals("REJECTED")) {
                        System.out.println("Sanctioned Amount: "
                                + roundMoney(d.sanctionedAmount));

                        System.out.println("Interest Rate: "
                                + d.interestRate + "%");
                    }

                    System.out.println("Decision: " + d.decision);
                });

        // STAGE 6: Portfolio summary
        long approved = decisions.stream()
                .filter(d -> d.decision.equals("APPROVED"))
                .count();

        long rejected = decisions.stream()
                .filter(d -> d.decision.equals("REJECTED"))
                .count();

        long manualReview = decisions.stream()
                .filter(d -> d.decision.equals("MANUAL REVIEW"))
                .count();

        double averageSanctioned = decisions.stream()
                .filter(d -> !d.decision.equals("REJECTED"))
                .map(d -> d.sanctionedAmount)
                .mapToDouble(BigDecimal::doubleValue)
                .average()
                .orElse(0);

        Optional<LoanDecision> highestRisk = decisions.stream()
                .max(Comparator.comparingDouble(d -> d.dti));

        System.out.println("\n========== PORTFOLIO SUMMARY ==========");

        System.out.println("Total Applications: " + decisions.size());
        System.out.println("Approved: " + approved);
        System.out.println("Rejected: " + rejected);
        System.out.println("Manual Review: " + manualReview);

        System.out.println("Average Sanctioned Amount: "
                + roundMoney(BigDecimal.valueOf(averageSanctioned)));

        highestRisk.ifPresent(d ->
                System.out.println("Highest-Risk Applicant: "
                        + d.application.applicationId
                        + " (DTI: " + d.dti + "%)"));
    }
}

