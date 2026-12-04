
/*
 * Scenario: Online Shopping URL Validation
 *
 * Validate website URLs using Regular Expressions.
 * URLs must start with HTTP or HTTPS and contain a domain.
 */

public class URLValidationSystem {

    public static void main(String[] args) {

        String[] urls = {
                "https://www.amazon.com",
                "http://google.com",
                "https://example.com/products",
                "ftp://website.com",
                "https://",
                "www.amazon.com"
        };

        String regex =
                "^https?://[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+(/.*)?$";

        for (String url : urls) {

            if (url.matches(regex)) {
                System.out.println(url + " - Valid URL");
            } else {
                System.out.println(url + " - Invalid URL");
            }
        }
    }
}
