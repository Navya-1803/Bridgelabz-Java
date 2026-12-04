
package FileIO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductInventorySystemTest {

    @TempDir
    Path tempDir;

    @Test
    void testAddAndReadProduct() throws IOException {

        Path file = tempDir.resolve("inventory.csv");

        ProductInventorySystem.addProduct(
                file.toString(),
                new ProductInventorySystem.Product(
                        "PR101", "Laptop", 50000, 5)
        );

        List<ProductInventorySystem.Product> products =
                ProductInventorySystem.readProducts(file.toString());

        assertEquals(1, products.size());

        assertEquals("Laptop", products.get(0).name);

        assertEquals(50000.0, products.get(0).price, 0.001);
    }

    @Test
    void testTotalInventoryValue() throws IOException {

        Path file = tempDir.resolve("inventory.csv");

        ProductInventorySystem.addProduct(
                file.toString(),
                new ProductInventorySystem.Product(
                        "PR101", "Laptop", 50000, 5)
        );

        ProductInventorySystem.addProduct(
                file.toString(),
                new ProductInventorySystem.Product(
                        "PR102", "Mouse", 500, 10)
        );

        assertEquals(
                255000.0,
                ProductInventorySystem.calculateTotalValue(
                        file.toString()),
                0.001
        );
    }

    @Test
    void testInvalidProduct() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new ProductInventorySystem.Product(
                        "PR101", "Laptop", -500, 5)
        );
    }

    @Test
    void testNegativeQuantity() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new ProductInventorySystem.Product(
                        "PR101", "Laptop", 50000, -2)
        );
    }
}
