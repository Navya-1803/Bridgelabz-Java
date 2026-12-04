
/*
 * Scenario: Customer Feedback Cleaning
 *
 * Remove special characters using Regular Expressions
 * while preserving alphabets, digits, and spaces.
 */

public class FeedbackCleaningSystem {

    public static void main(String[] args) {

        String feedback =
                "Hello!!! Welcome @2026 #Java";

        String cleanedFeedback =
                feedback.replaceAll("[^A-Za-z0-9 ]", "");

        System.out.println("Original Feedback: " + feedback);

        System.out.println("Cleaned Feedback: " + cleanedFeedback);
    }
}
