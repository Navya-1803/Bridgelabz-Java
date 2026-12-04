
package TDD;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    @Test
    void testAddProduct() {

        ShoppingCart cart = new ShoppingCart();

        cart.addProduct("Laptop", 50000);

        assertEquals(1, cart.getProductCount());
    }

    @Test
    void testRemoveProduct() {

        ShoppingCart cart = new ShoppingCart();

        cart.addProduct("Laptop", 50000);
        cart.removeProduct("Laptop");

        assertEquals(0, cart.getProductCount());
    }

    @Test
    void testCalculateTotal() {

        ShoppingCart cart = new ShoppingCart();

        cart.addProduct("Laptop", 50000);
        cart.addProduct("Mouse", 500);

        assertEquals(50500, cart.calculateTotal(), 0.001);
    }

    @Test
    void testApplyDiscount() {

        ShoppingCart cart = new ShoppingCart();

        cart.addProduct("Laptop", 50000);

        assertEquals(45000, cart.applyDiscount(10), 0.001);
    }

    @Test
    void testInvalidProductPrice() {

        ShoppingCart cart = new ShoppingCart();

        assertThrows(
                IllegalArgumentException.class,
                () -> cart.addProduct("Laptop", -500)
        );
    }

    @Test
    void testInvalidDiscount() {

        ShoppingCart cart = new ShoppingCart();

        assertThrows(
                IllegalArgumentException.class,
                () -> cart.applyDiscount(120)
        );
    }

    @Test
    void testRemoveNonExistingProduct() {

        ShoppingCart cart = new ShoppingCart();

        assertThrows(
                IllegalArgumentException.class,
                () -> cart.removeProduct("Mobile")
        );
    }
}
