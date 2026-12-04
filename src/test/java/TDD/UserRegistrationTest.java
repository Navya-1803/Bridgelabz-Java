
package TDD;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserRegistrationTest {

    @Test
    void testValidUsername() {

        UserRegistration registration =
                new UserRegistration();

        assertTrue(registration.isValidUsername("Rahul123"));
    }

    @Test
    void testInvalidUsername() {

        UserRegistration registration =
                new UserRegistration();

        assertFalse(registration.isValidUsername("Raj"));
    }

    @Test
    void testValidEmail() {

        UserRegistration registration =
                new UserRegistration();

        assertTrue(
                registration.isValidEmail("rahul@gmail.com"));
    }

    @Test
    void testInvalidEmail() {

        UserRegistration registration =
                new UserRegistration();

        assertFalse(
                registration.isValidEmail("rahulgmail.com"));
    }

    @Test
    void testValidPassword() {

        UserRegistration registration =
                new UserRegistration();

        assertTrue(registration.isValidPassword("Rahul123"));
    }

    @Test
    void testInvalidPassword() {

        UserRegistration registration =
                new UserRegistration();

        assertFalse(registration.isValidPassword("rahul123"));
    }

    @Test
    void testSuccessfulRegistration() {

        UserRegistration registration =
                new UserRegistration();

        assertTrue(
                registration.registerUser(
                        "Rahul123",
                        "rahul@gmail.com",
                        "Rahul123"
                )
        );

        assertEquals(1, registration.getRegisteredUserCount());
    }

    @Test
    void testDuplicateEmailRegistration() {

        UserRegistration registration =
                new UserRegistration();

        registration.registerUser(
                "Rahul123", "rahul@gmail.com", "Rahul123");

        assertThrows(
                IllegalStateException.class,
                () -> registration.registerUser(
                        "Priya123",
                        "RAHUL@gmail.com",
                        "Priya123")
        );
    }

    @Test
    void testInvalidRegistration() {

        UserRegistration registration =
                new UserRegistration();

        assertThrows(
                IllegalArgumentException.class,
                () -> registration.registerUser(
                        "Raj",
                        "rahul@gmail.com",
                        "Rahul123")
        );

        assertEquals(0, registration.getRegisteredUserCount());
    }

    @Test
    void testEmailRegistrationIsCaseInsensitive() {

        UserRegistration registration =
                new UserRegistration();

        registration.registerUser(
                "Rahul123", "rahul@gmail.com", "Rahul123");

        assertTrue(registration.isRegistered("RAHUL@gmail.com"));
    }
}
