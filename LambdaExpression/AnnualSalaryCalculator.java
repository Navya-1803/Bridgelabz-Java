
import java.util.function.Function;

/*
 * Scenario: Employee Annual Salary Calculation
 *
 * Use Function<T, R> to accept a monthly salary
 * and return the annual salary.
 */

public class AnnualSalaryCalculator {

    public static void main(String[] args) {

        Function<Double, Double> annualSalary =
                monthlySalary -> monthlySalary * 12;

        double monthlySalary = 45000.0;

        double annual = annualSalary.apply(monthlySalary);

        System.out.println("Monthly Salary: " + monthlySalary);

        System.out.println("Annual Salary: " + annual);
    }
}
