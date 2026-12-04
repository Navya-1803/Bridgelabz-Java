
/*
 * Scenario: Employee Salary Management
 *
 * Use bounded generics to ensure that only numeric
 * values can be passed to the SalaryCalculator class.
 */

class SalaryCalculator<T extends Number> {

    private T[] salaries;

    SalaryCalculator(T[] salaries) {
        this.salaries = salaries;
    }

    double calculateAverage() {

        double total = 0;

        for (T salary : salaries) {
            total += salary.doubleValue();
        }

        return total / salaries.length;
    }
}

public class EmployeeSalaryCalculator {

    public static void main(String[] args) {

        Integer[] salary1 = {30000, 40000, 50000};

        Double[] salary2 = {25000.50, 35000.50, 45000.50};

        SalaryCalculator<Integer> calculator1 =
                new SalaryCalculator<>(salary1);

        SalaryCalculator<Double> calculator2 =
                new SalaryCalculator<>(salary2);

        System.out.println("Average Salary 1: "
                + calculator1.calculateAverage());

        System.out.println("Average Salary 2: "
                + calculator2.calculateAverage());
    }
}
