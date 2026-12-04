
/*
 * Scenario: Employee Portal Password Validation
 *
 * Validate password strength using Regex lookaheads.
 */

public class PasswordStrengthChecker {

    public static void main(String[] args) {

        String[] passwords = {
                "Hello@123",
                "password123",
                "HELLO@123",
                "HelloWorld@",
                "Hi@12",
                "Java#2026"
        };

        String regex =
                "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";

        for (String password : passwords) {

            if (password.matches(regex)) {
                System.out.println(password + " - Strong Password");
            } else {
                System.out.println(password + " - Weak Password");
            }
        }
    }
}
