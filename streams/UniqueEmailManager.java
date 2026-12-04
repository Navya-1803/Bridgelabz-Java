import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
 * Scenario: Unique Email Management System
 *
 * A company wants to remove duplicate email addresses
 * from employee registration records.
 *
 * Requirements:
 * 1. Store email addresses in a List.
 * 2. Use distinct() to remove duplicates.
 * 3. Collect unique emails into a new List.
 * 4. Display unique email addresses.
 * 5. Count the unique email addresses.
 */

public class UniqueEmailManager {

    public static void main(String[] args) {

        List<String> emails = Arrays.asList(
                "rahul@gmail.com",
                "priya@gmail.com",
                "amit@gmail.com",
                "rahul@gmail.com",
                "priya@gmail.com",
                "sneha@gmail.com"
        );

        // Remove duplicate email addresses.
        List<String> uniqueEmails = emails.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Unique Email Addresses:");

        uniqueEmails.forEach(System.out::println);

        System.out.println("Total Unique Emails: "
                + uniqueEmails.size());
    }
}