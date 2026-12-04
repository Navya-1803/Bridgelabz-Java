
package TDD;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    PasswordValidator validator = new PasswordValidator();

    @Test
    void testValidPassword() {
        assertTrue(validator.isValid("Java@123"));
    }

    @Test
    void testPasswordWithoutUppercase() {
        assertFalse(validator.isValid("java@123"));
    }

    @Test
    void testPasswordWithoutLowercase() {
        assertFalse(validator.isValid("JAVA@123"));
    }

    @Test
    void testPasswordWithoutDigit() {
        assertFalse(validator.isValid("Java@abcd"));
    }

    @Test
    void testPasswordWithoutSpecialCharacter() {
        assertFalse(validator.isValid("Java1234"));
    }

    @Test
    void testPasswordLessThanEightCharacters() {
        assertFalse(validator.isValid("Ja@123"));
    }

    @Test
    void testNullPassword() {
        assertFalse(validator.isValid(null));
    }
}
