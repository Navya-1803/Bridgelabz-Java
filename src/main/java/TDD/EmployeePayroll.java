
package TDD;

public class EmployeePayroll {

    private double basicSalary;

    public EmployeePayroll(double basicSalary) {

        if (basicSalary < 0) {
            throw new IllegalArgumentException(
                    "Basic salary cannot be negative");
        }

        this.basicSalary = basicSalary;
    }

    public double calculateHRA() {
        return basicSalary * 0.20;
    }

    public double calculateDA() {
        return basicSalary * 0.10;
    }

    public double calculateGrossSalary() {
        return basicSalary + calculateHRA() + calculateDA();
    }

    public double calculateTax() {
        return calculateGrossSalary() * 0.10;
    }

    public double calculateNetSalary() {
        return calculateGrossSalary() - calculateTax();
    }
}
