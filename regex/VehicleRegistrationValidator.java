
/*
 * Scenario: Indian Vehicle Registration System
 *
 * Validate vehicle registration numbers using Regex.
 *
 * Expected format: AA00AA0000
 * AA   - State code
 * 00   - RTO code
 * AA   - Series code
 * 0000 - Vehicle number
 */

public class VehicleRegistrationValidator {

    public static void main(String[] args) {

        String[] vehicleNumbers = {
                "TN09AB1234",
                "DL05CD5678",
                "KA03EF9012",
                "TN9AB1234",
                "1234AB5678",
                "MH12XY7890"
        };

        String regex = "^[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}$";

        for (String number : vehicleNumbers) {

            if (number.matches(regex)) {
                System.out.println(number + " - Valid Registration");
            } else {
                System.out.println(number + " - Invalid Registration");
            }
        }
    }
}
