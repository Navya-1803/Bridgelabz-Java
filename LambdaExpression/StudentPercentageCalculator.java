
/*
 * Scenario: Student Result Management
 *
 * Use a lambda expression with multiple parameters
 * to calculate student percentage.
 */

@FunctionalInterface
interface PercentageCalculator {

    double calculate(double obtainedMarks, double totalMarks);
}

public class StudentPercentageCalculator {

    public static void main(String[] args) {

        PercentageCalculator calculator =
                (obtained, total) -> (obtained / total) * 100;

        double percentage = calculator.calculate(450, 500);

        System.out.println("Student Percentage: " + percentage + "%");
    }
}
