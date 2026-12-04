
package Multithreading;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WarehouseInventorySystemTest {

    @Test
    void testProduceProduct() throws InterruptedException {

        WarehouseInventorySystem.Warehouse warehouse =
                new WarehouseInventorySystem.Warehouse(2);

        warehouse.produce("Laptop");

        assertEquals(1, warehouse.getSize());
    }

    @Test
    void testConsumeProduct() throws InterruptedException {

        WarehouseInventorySystem.Warehouse warehouse =
                new WarehouseInventorySystem.Warehouse(2);

        warehouse.produce("Laptop");

        String result = warehouse.consume();

        assertEquals("Laptop", result);
        assertEquals(0, warehouse.getSize());
    }

    @Test
    void testWarehouseCapacity() throws InterruptedException {

        WarehouseInventorySystem.Warehouse warehouse =
                new WarehouseInventorySystem.Warehouse(2);

        warehouse.produce("Laptop");
        warehouse.produce("Mobile");

        assertEquals(2, warehouse.getSize());
    }

    @Test
    void testInvalidCapacity() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new WarehouseInventorySystem.Warehouse(0)
        );
    }
}
