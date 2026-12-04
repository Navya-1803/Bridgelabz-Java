
/*
 * Scenario: Banking Mobile Number Validation
 *
 * Validate Indian mobile numbers.
 * The number must contain exactly 10 digits
 * and start with a digit between 6 and 9.
 */

public class MobileNumberValidation {

    public static void main(String[] args) {

        String[] numbers = {
                "9876543210",
                "6123456789",
                "5123456789",
                "987654321",
                "98765abc10"
        };

        String regex = "^[6-9][0-9]{9}$";

        for (String number : numbers) {

            if (number.matches(regex)) {
                System.out.println(number + " - Valid Number");
            } else {
                System.out.println(number + " - Invalid Number");
            }
        }
    }
}
