
/*
 * Scenario: User Registration System
 *
 * Validate a user's name using Regular Expressions.
 * The name should contain only alphabets and spaces
 * and must have at least 3 characters.
 */

public class NameValidationSystem {

    public static void main(String[] args) {

        String[] names = {
                "Rahul Sharma",
                "Priya",
                "A1mit",
                "Jo",
                "John@Doe"
        };

        String regex = "[A-Za-z ]{3,}";

        for (String name : names) {

            if (name.matches(regex)) {
                System.out.println(name + " - Valid Name");
            } else {
                System.out.println(name + " - Invalid Name");
            }
        }
    }
}
