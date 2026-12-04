
package Annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ServiceMetadataDemoTest {

    @Test
    void testUserServiceAnnotation() {

        ServiceInfo info =
                UserService.class.getAnnotation(ServiceInfo.class);

        assertNotNull(info);

        assertEquals("Rahul", info.developer());

        assertEquals("1.0", info.version());

        assertEquals(
                "Handles customer registration",
                info.description()
        );
    }

    @Test
    void testPaymentServiceAnnotation() {

        ServiceInfo info =
                PaymentService.class.getAnnotation(ServiceInfo.class);

        assertNotNull(info);

        assertEquals("Priya", info.developer());

        assertEquals("2.0", info.version());

        assertEquals(
                "Handles payment processing",
                info.description()
        );
    }

    @Test
    void testAnnotationRetention() {

        Retention retention =
                ServiceInfo.class.getAnnotation(Retention.class);

        assertEquals(
                RetentionPolicy.RUNTIME,
                retention.value()
        );
    }
}
