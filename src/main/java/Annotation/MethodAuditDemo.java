
package Annotation;

import java.lang.annotation.*;
import java.lang.reflect.*;

// Custom annotation for auditing methods
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface AuditLog {

    String operation();

    String description();
}

// Banking service
class BankingService {

    @AuditLog(
            operation = "MONEY TRANSFER",
            description = "Transfers money between accounts"
    )
    public void transferMoney() {

        System.out.println("Money transferred successfully.");
    }

    @AuditLog(
            operation = "WITHDRAWAL",
            description = "Withdraws money from an account"
    )
    public void withdrawMoney() {

        System.out.println("Money withdrawn successfully.");
    }

    // This method is not audited
    public void checkBalance() {

        System.out.println("Account balance checked.");
    }
}

// Audit processor
class AuditProcessor {

    static void executeAuditedMethods(Object service)
            throws Exception {

        Method[] methods = service.getClass().getDeclaredMethods();

        for (Method method : methods) {

            // Process only methods with AuditLog annotation
            if (method.isAnnotationPresent(AuditLog.class)) {

                AuditLog audit =
                        method.getAnnotation(AuditLog.class);

                System.out.println("\n===== AUDIT LOG =====");

                System.out.println("Operation: "
                        + audit.operation());

                System.out.println("Description: "
                        + audit.description());

                // Execute the annotated method
                method.invoke(service);

                System.out.println("Audit Status: COMPLETED");
            }
        }
    }
}

public class MethodAuditDemo {

    public static void main(String[] args) throws Exception {

        BankingService bankingService =
                new BankingService();

        System.out.println("===== BANKING AUDIT SYSTEM =====");

        AuditProcessor.executeAuditedMethods(bankingService);

        System.out.println("\nChecking non-audited method:");

        bankingService.checkBalance();
    }
}
