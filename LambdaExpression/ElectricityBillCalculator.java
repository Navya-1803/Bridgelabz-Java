
import java.util.function.BinaryOperator;

/*
 * Scenario: Electricity Bill Calculation
 *
 * Use BinaryOperator to add electricity charges
 * and additional service charges.
 */

public class ElectricityBillCalculator {

    public static void main(String[] args) {

        BinaryOperator<Double> calculateBill =
                (electricityCharge, serviceCharge) ->
                        electricityCharge + serviceCharge;

        double electricityCharge = 1250.0;
        double serviceCharge = 150.0;

        double totalBill = calculateBill.apply(
                electricityCharge,
                serviceCharge
        );

        System.out.println("Electricity Charge: " + electricityCharge);

        System.out.println("Service Charge: " + serviceCharge);

        System.out.println("Total Bill: " + totalBill);
    }
}
