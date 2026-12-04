
package Annotation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductValidationDemoTest {

    private final ProductValidator validator =
            new ProductValidator();

    @Test
    void testValidProduct() throws IllegalAccessException {

        Product product = new Product("Laptop", 75000);

        assertTrue(ProductValidator.validate(product));
    }

    @Test
    void testZeroPriceProduct() throws IllegalAccessException {

        Product product = new Product("Mobile", 0);

        assertFalse(ProductValidator.validate(product));
    }

    @Test
    void testNegativePriceProduct() throws IllegalAccessException {

        Product product = new Product("Headphones", -500);

        assertFalse(ProductValidator.validate(product));
    }

    @Test
    void testPositiveAmountAnnotationPresent() throws Exception {

        assertTrue(
                Product.class
                        .getDeclaredField("price")
                        .isAnnotationPresent(PositiveAmount.class)
        );
    }
}
