
/*
 * Scenario: Banking Interest Calculation
 *
 * Create a custom functional interface and implement
 * it using lambda expressions for different interest rates.
 */

@FunctionalInterface
interface InterestCalculator {

    double calculateInterest(double principal, int time);
}

public class BankInterestCalculator {

    public static void main(String[] args) {

        InterestCalculator savings =
                (principal, time) ->
                        (principal * 4 * time) / 100;

        InterestCalculator fixedDeposit =
                (principal, time) ->
                        (principal * 7 * time) / 100;

        double principal = 50000;
        int time = 2;

        System.out.println("Savings Interest: "
                + savings.calculateInterest(principal, time));

        System.out.println("Fixed Deposit Interest: "
                + fixedDeposit.calculateInterest(principal, time));
    }
}
