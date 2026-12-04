
package TDD;

import java.util.*;

public class UserRegistration {

    private final Map<String, String> registeredUsers =
            new HashMap<>();

    public boolean registerUser(
            String username,
            String email,
            String password) {

        if (!isValidUsername(username)) {
            throw new IllegalArgumentException(
                    "Invalid username");
        }

        if (!isValidEmail(email)) {
            throw new IllegalArgumentException(
                    "Invalid email");
        }

        if (!isValidPassword(password)) {
            throw new IllegalArgumentException(
                    "Invalid password");
        }

        String normalizedEmail = email.toLowerCase(
                Locale.ROOT);

        if (registeredUsers.containsKey(normalizedEmail)) {
            throw new IllegalStateException(
                    "Email already registered");
        }

        registeredUsers.put(normalizedEmail, username);

        return true;
    }

    public boolean isValidUsername(String username) {

        return username != null
                && username.trim().length() >= 5;
    }

    public boolean isValidEmail(String email) {

        return email != null
                && email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public boolean isValidPassword(String password) {

        if (password == null || password.length() < 8) {
            return false;
        }

        boolean uppercase = false;
        boolean lowercase = false;
        boolean digit = false;

        for (char ch : password.toCharArray()) {

            if (Character.isUpperCase(ch)) {
                uppercase = true;
            }

            if (Character.isLowerCase(ch)) {
                lowercase = true;
            }

            if (Character.isDigit(ch)) {
                digit = true;
            }
        }

        return uppercase && lowercase && digit;
    }

    public int getRegisteredUserCount() {
        return registeredUsers.size();
    }

    public boolean isRegistered(String email) {

        if (email == null) {
            return false;
        }

        return registeredUsers.containsKey(
                email.toLowerCase(Locale.ROOT));
    }
}
