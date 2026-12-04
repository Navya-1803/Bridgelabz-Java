
package FileIO;

import java.io.*;
import java.util.*;

public class ProductInventorySystem {

    static class Product {

        String productId;
        String name;
        double price;
        int quantity;

        Product(String productId, String name,
                double price, int quantity) {

            if (productId == null || productId.trim().isEmpty()
                    || name == null || name.trim().isEmpty()
                    || price <= 0 || quantity < 0) {

                throw new IllegalArgumentException(
                        "Invalid product details");
            }

            this.productId = productId;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        double getInventoryValue() {
            return price * quantity;
        }
    }

    // Write product details into the CSV file
    public static void addProduct(
            String fileName, Product product) throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(fileName, true))) {

            writer.write(
                    product.productId + ","
                            + product.name + ","
                            + product.price + ","
                            + product.quantity
            );

            writer.newLine();
        }
    }

    // Read product details from the CSV file
    public static List<Product> readProducts(String fileName)
            throws IOException {

        List<Product> products = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    throw new IOException(
                            "Invalid inventory record: " + line);
                }

                try {
                    products.add(new Product(
                            data[0],
                            data[1],
                            Double.parseDouble(data[2]),
                            Integer.parseInt(data[3])
                    ));
                } catch (IllegalArgumentException e) {
                    throw new IOException(
                            "Invalid inventory record: " + line, e);
                }
            }
        }

        return products;
    }

    // Calculate total inventory value
    public static double calculateTotalValue(String fileName)
            throws IOException {

        return readProducts(fileName).stream()
                .mapToDouble(Product::getInventoryValue)
                .sum();
    }

    public static void main(String[] args) throws IOException {

        String fileName = "inventory.csv";

        addProduct(fileName,
                new Product("PR101", "Laptop", 50000, 5));

        addProduct(fileName,
                new Product("PR102", "Mouse", 500, 10));

        List<Product> products = readProducts(fileName);

        System.out.println("===== PRODUCT INVENTORY =====");

        products.forEach(product ->
                System.out.println(
                        product.productId + " - "
                                + product.name + " - "
                                + product.getInventoryValue()
                )
        );

        System.out.println("Total Inventory Value: "
                + calculateTotalValue(fileName));
    }
}
