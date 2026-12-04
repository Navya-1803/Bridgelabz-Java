
package Annotation;

import org.junit.jupiter.api.Test;
import java.lang.reflect.*;
import static org.junit.jupiter.api.Assertions.*;

class MethodAuditDemoTest {

    @Test
    void testTransferMethodHasAuditAnnotation()
            throws Exception {

        Method method =
                BankingService.class.getDeclaredMethod(
                        "transferMoney");

        assertTrue(
                method.isAnnotationPresent(AuditLog.class)
        );

        AuditLog audit =
                method.getAnnotation(AuditLog.class);

        assertEquals("MONEY TRANSFER", audit.operation());

        assertEquals(
                "Transfers money between accounts",
                audit.description()
        );
    }

    @Test
    void testWithdrawalMethodHasAuditAnnotation()
            throws Exception {

        Method method =
                BankingService.class.getDeclaredMethod(
                        "withdrawMoney");

        assertTrue(
                method.isAnnotationPresent(AuditLog.class)
        );

        AuditLog audit =
                method.getAnnotation(AuditLog.class);

        assertEquals("WITHDRAWAL", audit.operation());
    }

    @Test
    void testBalanceMethodDoesNotHaveAuditAnnotation()
            throws Exception {

        Method method =
                BankingService.class.getDeclaredMethod(
                        "checkBalance");

        assertFalse(
                method.isAnnotationPresent(AuditLog.class)
        );
    }

    @Test
    void testAuditAnnotationRetention() {

        Retention retention =
                AuditLog.class.getAnnotation(Retention.class);

        assertEquals(
                RetentionPolicy.RUNTIME,
                retention.value()
        );
    }
}
