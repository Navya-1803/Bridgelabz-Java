
package TDD;

public class TemperatureConverter {

    public double celsiusToFahrenheit(double celsius) {

        validateCelsius(celsius);

        return (celsius * 9 / 5) + 32;
    }

    public double fahrenheitToCelsius(double fahrenheit) {

        if (fahrenheit < -459.67) {
            throw new IllegalArgumentException(
                    "Temperature below absolute zero");
        }

        return (fahrenheit - 32) * 5 / 9;
    }

    public double celsiusToKelvin(double celsius) {

        validateCelsius(celsius);

        return celsius + 273.15;
    }

    private void validateCelsius(double celsius) {

        if (celsius < -273.15) {
            throw new IllegalArgumentException(
                    "Temperature below absolute zero");
        }
    }
}
