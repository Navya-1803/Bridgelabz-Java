
import java.util.*;
import java.util.regex.*;

public class CustomerAccountRecoverySystem {

    static class Account {
        String accountId;
        String customerName;
        String mobileNumber;
        String accountType;
        double balance;
        String status;

        Account(String accountId, String customerName,
                String mobileNumber, String accountType,
                double balance, String status) {

            this.accountId = accountId;
            this.customerName = customerName;
            this.mobileNumber = mobileNumber;
            this.accountType = accountType;
            this.balance = balance;
            this.status = status;
        }
    }

    static class AccountRepository {

        private final Map<String, Account> accounts = new HashMap<>();

        void addAccount(Account account) {

            if (!account.mobileNumber.matches("\\d{10}")) {
                throw new IllegalArgumentException(
                        "Mobile number must contain exactly 10 digits");
            }

            if (accounts.containsKey(account.mobileNumber)) {
                throw new IllegalArgumentException(
                        "Duplicate mobile number");
            }

            accounts.put(account.mobileNumber, account);
        }

        // Return Optional instead of null
        Optional<Account> findByMobileNumber(String mobileNumber) {
            return Optional.ofNullable(accounts.get(mobileNumber));
        }
    }

    public static void main(String[] args) {

        AccountRepository repository = new AccountRepository();

        repository.addAccount(new Account(
                "A101", "Rahul", "9876543210",
                "SAVINGS", 50000, "ACTIVE"));

        repository.addAccount(new Account(
                "A102", "Priya", "9876543211",
                "CURRENT", 75000, "INACTIVE"));

        repository.addAccount(new Account(
                "A103", "Arjun", "9876543212",
                "SAVINGS", 25000, "ACTIVE"));

        List<String> searchNumbers = Arrays.asList(
                "9876543210",
                "9876543211",
                "9876543215"
        );

        System.out.println("========== ACCOUNT SEARCH ==========");

        for (String mobile : searchNumbers) {

            System.out.println("\nMobile: " + mobile);

            Optional<Account> account =
                    repository.findByMobileNumber(mobile);

            // Generate a guest response only if account is missing
            String guestResponse = account
                    .map(a -> "Existing customer")
                    .orElseGet(() ->
                            "Temporary guest session created");

            if (!account.isPresent()) {
                System.out.println("Account Found: NO");
                System.out.println("Message: Account not found.");
                System.out.println("Guest Response: " + guestResponse);
                continue;
            }

            System.out.println("Account Found: YES");

            Account found = account.get();

            System.out.println("Customer: " + found.customerName);
            System.out.println("Account ID: " + found.accountId);

            // Only ACTIVE accounts are valid for transactions
            account.filter(a -> a.status.equals("ACTIVE"))
                    .ifPresent(a -> {
                        System.out.println("Balance: " + a.balance);
                        System.out.println("Status: ACTIVE");
                    });

            account.filter(a -> a.status.equals("INACTIVE"))
                    .ifPresent(a -> {
                        System.out.println("Status: INACTIVE");
                        System.out.println(
                                "Message: Account is not available for transactions.");
                    });
        }
    }
}
