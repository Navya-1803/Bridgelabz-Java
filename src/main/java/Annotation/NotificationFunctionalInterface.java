
package Annotation;

// Custom functional interface
@FunctionalInterface
interface Notification {

    void sendNotification(String message);
}

public class NotificationFunctionalInterface {

    public static void main(String[] args) {

        // Email notification using lambda
        Notification email = message ->
                System.out.println("Email Sent: " + message);

        // SMS notification using lambda
        Notification sms = message ->
                System.out.println("SMS Sent: " + message);

        // WhatsApp notification using lambda
        Notification whatsapp = message ->
                System.out.println("WhatsApp Sent: " + message);

        String message = "Your order has been confirmed!";

        System.out.println("===== NOTIFICATION SERVICE =====");

        email.sendNotification(message);

        sms.sendNotification(message);

        whatsapp.sendNotification(message);
    }
}
