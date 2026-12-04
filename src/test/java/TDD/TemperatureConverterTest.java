
package TDD;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TemperatureConverterTest {

    TemperatureConverter converter =
            new TemperatureConverter();

    @Test
    void testCelsiusToFahrenheit() {

        assertEquals(
                98.6,
                converter.celsiusToFahrenheit(37),
                0.001
        );
    }

    @Test
    void testFahrenheitToCelsius() {

        assertEquals(
                37,
                converter.fahrenheitToCelsius(98.6),
                0.001
        );
    }

    @Test
    void testCelsiusToKelvin() {

        assertEquals(
                273.15,
                converter.celsiusToKelvin(0),
                0.001
        );
    }

    @Test
    void testAbsoluteZero() {

        assertEquals(
                0,
                converter.celsiusToKelvin(-273.15),
                0.001
        );
    }

    @Test
    void testBelowAbsoluteZero() {

        assertThrows(
                IllegalArgumentException.class,
                () -> converter.celsiusToKelvin(-300)
        );
    }

    @Test
    void testNegativeFahrenheitBelowAbsoluteZero() {

        assertThrows(
                IllegalArgumentException.class,
                () -> converter.fahrenheitToCelsius(-500)
        );
    }
}
