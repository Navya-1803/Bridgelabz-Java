
package Annotation;

import java.lang.annotation.*;
import java.lang.reflect.*;

// Custom annotation
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface ServiceInfo {

    String developer();

    String version();

    String description();
}

// First service
@ServiceInfo(
        developer = "Rahul",
        version = "1.0",
        description = "Handles customer registration"
)
class UserService {

    void execute() {
        System.out.println("User Service Executed");
    }
}

// Second service
@ServiceInfo(
        developer = "Priya",
        version = "2.0",
        description = "Handles payment processing"
)
class PaymentService {

    void execute() {
        System.out.println("Payment Service Executed");
    }
}

public class ServiceMetadataDemo {

    public static void main(String[] args) {

        displayMetadata(UserService.class);

        displayMetadata(PaymentService.class);
    }

    // Read custom annotation information using Reflection
    static void displayMetadata(Class<?> serviceClass) {

        ServiceInfo info =
                serviceClass.getAnnotation(ServiceInfo.class);

        if (info != null) {

            System.out.println("\n===== SERVICE INFORMATION =====");

            System.out.println("Service: "
                    + serviceClass.getSimpleName());

            System.out.println("Developer: "
                    + info.developer());

            System.out.println("Version: "
                    + info.version());

            System.out.println("Description: "
                    + info.description());
        }
    }
}
