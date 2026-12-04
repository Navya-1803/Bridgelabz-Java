
package Annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LegacyPayrollSystemTest {

    private final PayrollService payroll =
            new PayrollService();

    @Test
    void testOldSalaryCalculation() {

        assertEquals(
                55000.0,
                payroll.calculateOldSalary(50000)
        );
    }

    @Test
    void testNewSalaryCalculation() {

        assertEquals(
                67500.0,
                payroll.calculateNewSalary(50000)
        );
    }

    @Test
    void testDeprecatedAnnotationPresent() throws Exception {

        assertTrue(
                PayrollService.class
                        .getMethod(
                                "calculateOldSalary",
                                double.class)
                        .isAnnotationPresent(Deprecated.class)
        );
    }
}
