
package TDD;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeePayrollTest {

    @Test
    void testHRA() {

        EmployeePayroll payroll = new EmployeePayroll(50000);

        assertEquals(10000, payroll.calculateHRA(), 0.001);
    }

    @Test
    void testDA() {

        EmployeePayroll payroll = new EmployeePayroll(50000);

        assertEquals(5000, payroll.calculateDA(), 0.001);
    }

    @Test
    void testGrossSalary() {

        EmployeePayroll payroll = new EmployeePayroll(50000);

        assertEquals(
                65000,
                payroll.calculateGrossSalary(),
                0.001
        );
    }

    @Test
    void testTax() {

        EmployeePayroll payroll = new EmployeePayroll(50000);

        assertEquals(6500, payroll.calculateTax(), 0.001);
    }

    @Test
    void testNetSalary() {

        EmployeePayroll payroll = new EmployeePayroll(50000);

        assertEquals(
                58500,
                payroll.calculateNetSalary(),
                0.001
        );
    }

    @Test
    void testNegativeSalary() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new EmployeePayroll(-50000)
        );
    }
}
