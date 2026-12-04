
import java.util.regex.*;

/*
 * Scenario: E-Commerce Product Information
 *
 * Extract all numeric values from a product description
 * using Pattern and Matcher.
 */

public class NumberExtractionSystem {

    public static void main(String[] args) {

        String description =
                "Laptop costs 55000 and Mouse costs 1200";

        Pattern pattern = Pattern.compile("\\d+");

        Matcher matcher = pattern.matcher(description);

        System.out.println("Extracted Numbers:");

        while (matcher.find()) {

            System.out.println(matcher.group());
        }
    }
}
