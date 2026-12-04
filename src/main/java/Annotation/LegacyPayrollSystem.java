
package Annotation;

class PayrollService {

    // Old method that should no longer be used
    @Deprecated
    public double calculateOldSalary(double basicSalary) {

        return basicSalary + (basicSalary * 0.10);
    }

    // New improved salary calculation method
    public double calculateNewSalary(double basicSalary) {

        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.15;

        return basicSalary + hra + da;
    }
}

public class LegacyPayrollSystem {

    @SuppressWarnings("deprecation")
    public static void main(String[] args) {

        PayrollService payroll = new PayrollService();

        double basicSalary = 50000;

        double oldSalary =
                payroll.calculateOldSalary(basicSalary);

        double newSalary =
                payroll.calculateNewSalary(basicSalary);

        System.out.println("===== PAYROLL SYSTEM =====");

        System.out.println("Basic Salary: " + basicSalary);

        System.out.println("Old Salary Calculation: "
                + oldSalary);

        System.out.println("New Salary Calculation: "
                + newSalary);
    }
}
