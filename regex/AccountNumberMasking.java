
/*
 * Scenario: Banking Account Number Masking
 *
 * Use Regex and replaceAll() to hide all digits
 * except the last four digits of an account number.
 */

public class AccountNumberMasking {

    public static void main(String[] args) {

        String accountNumber = "123456789012";

        String maskedNumber =
                accountNumber.replaceAll("\\d(?=\\d{4})", "*");

        System.out.println("Original Account: " + accountNumber);

        System.out.println("Masked Account: " + maskedNumber);
    }
}
