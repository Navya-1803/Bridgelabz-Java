
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class InsuranceClaimFraudAssessment {

    static class Claim {
        String claimId;
        String policyId;
        double claimAmount;
        int policyAgeMonths;
        int previousClaims;
        boolean documentsVerified;
        String category;
        double insuredValue;

        Claim(String claimId, String policyId,
              double claimAmount, int policyAgeMonths,
              int previousClaims, boolean documentsVerified,
              String category, double insuredValue) {

            if (claimAmount <= 0 || policyAgeMonths < 0
                    || previousClaims < 0 || insuredValue <= 0) {
                throw new IllegalArgumentException("Invalid claim details");
            }

            this.claimId = claimId;
            this.policyId = policyId;
            this.claimAmount = claimAmount;
            this.policyAgeMonths = policyAgeMonths;
            this.previousClaims = previousClaims;
            this.documentsVerified = documentsVerified;
            this.category = category;
            this.insuredValue = insuredValue;
        }
    }

    @FunctionalInterface
    interface ClaimEvaluator {
        int evaluate(Claim claim);
    }

    public static void main(String[] args) {

        List<Claim> claims = Arrays.asList(
                new Claim("C101", "POL101", 600000, 2,
                        4, false, "HEALTH", 700000),

                new Claim("C102", "POL102", 100000, 24,
                        1, true, "VEHICLE", 500000),

                new Claim("C103", "POL103", 550000, 12,
                        4, true, "HEALTH", 1000000),

                new Claim("C104", "POL104", 200000, 1,
                        0, false, "PROPERTY", 500000),

                new Claim("C105", "POL105", 700000, 6,
                        2, false, "VEHICLE", 800000)
        );

        // Validate unique claim IDs
        Set<String> claimIds = new HashSet<>();

        claims.forEach(c -> {
            if (!claimIds.add(c.claimId)) {
                throw new IllegalArgumentException(
                        "Duplicate claim ID: " + c.claimId);
            }
        });

        // Each risk calculation is independent
        Function<Claim, Integer> amountRisk =
                c -> c.claimAmount > 500000 ? 30 : 0;

        Function<Claim, Integer> policyAgeRisk =
                c -> c.policyAgeMonths < 3 ? 25 : 0;

        Function<Claim, Integer> frequencyRisk =
                c -> c.previousClaims > 3 ? 20 : 0;

        Function<Claim, Integer> documentRisk =
                c -> !c.documentsVerified ? 35 : 0;

        Function<Claim, Integer> insuredValueRisk =
                c -> c.claimAmount > 0.80 * c.insuredValue ? 25 : 0;

        // Combine risk points
        BinaryOperator<Integer> addRisk =
                (a, b) -> a + b;

        // Build scoring pipeline
        ClaimEvaluator evaluator = c -> Math.min(100,
                addRisk.apply(
                        addRisk.apply(amountRisk.apply(c),
                                policyAgeRisk.apply(c)),
                        addRisk.apply(
                                addRisk.apply(frequencyRisk.apply(c),
                                        documentRisk.apply(c)),
                                insuredValueRisk.apply(c)
                        )
                ));

        // andThen converts score into risk category
        Function<Claim, String> riskPipeline =
                ((Function<Claim, Integer>) evaluator::evaluate)
                        .andThen(score -> {
                            if (score <= 30) return "LOW RISK";
                            if (score <= 60) return "MEDIUM RISK";
                            return "HIGH RISK";
                        });

        System.out.println("========== HIGH RISK CLAIMS ==========");

        claims.stream()
                .filter(c -> evaluator.evaluate(c) > 60)
                .collect(Collectors.toMap(
                        c -> c.claimId,
                        Function.identity(),
                        (first, second) -> first,
                        LinkedHashMap::new
                ))
                .values()
                .forEach(c -> {

                    int score = evaluator.evaluate(c);

                    System.out.println("Claim ID: " + c.claimId);
                    System.out.println("Risk Score: " + score);
                    System.out.println("Classification: "
                            + riskPipeline.apply(c));
                    System.out.println();
                });
    }
}
