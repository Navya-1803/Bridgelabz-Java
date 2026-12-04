
import java.util.*;

public class ProductRecommendationFallback {

    static class Product {
        String productId;
        String name;
        double originalPrice;
        Optional<Double> promotionalPrice;
        String availability;
        String category;

        Product(String productId, String name,
                double originalPrice, Double promotionalPrice,
                String availability, String category) {

            if (originalPrice <= 0 || promotionalPrice != null
                    && promotionalPrice < 0) {
                throw new IllegalArgumentException(
                        "Invalid product price");
            }

            this.productId = productId;
            this.name = name;
            this.originalPrice = originalPrice;
            this.promotionalPrice =
                    Optional.ofNullable(promotionalPrice);
            this.availability = availability;
            this.category = category;
        }
    }

    static class ProductRepository {

        private final Map<String, Product> products =
                new HashMap<>();

        void addProduct(Product product) {
            products.put(product.productId, product);
        }

        Optional<Product> findById(String productId) {
            return Optional.ofNullable(products.get(productId));
        }
    }

    public static void main(String[] args) {

        ProductRepository repository = new ProductRepository();

        repository.addProduct(new Product(
                "PR101", "Laptop", 80000, 70000.0,
                "AVAILABLE", "ELECTRONICS"));

        repository.addProduct(new Product(
                "PR102", "Mobile", 30000, null,
                "AVAILABLE", "ELECTRONICS"));

        repository.addProduct(new Product(
                "PR103", "Headphones", 5000, 6000.0,
                "AVAILABLE", "ACCESSORIES"));

        repository.addProduct(new Product(
                "PR104", "Monitor", 15000, 12000.0,
                "OUT_OF_STOCK", "ELECTRONICS"));

        List<String> searchIds =
                Arrays.asList("PR101", "PR102", "PR103",
                        "PR104", "PR105");

        System.out.println("========== PRODUCT SEARCH ==========");

        for (String id : searchIds) {

            Optional<Product> product = repository.findById(id);

            if (!product.isPresent()) {
                String fallback = product
                        .map(p -> p.name)
                        .orElseGet(() ->
                                "No product information available.");

                System.out.println("\nProduct: " + id);
                System.out.println("Status: PRODUCT NOT FOUND");
                System.out.println("Fallback: " + fallback);
                continue;
            }

            // Only available products can be recommended
            Optional<Product> availableProduct =
                    product.filter(p ->
                            p.availability.equals("AVAILABLE"));

            if (!availableProduct.isPresent()) {
                System.out.println("\nProduct: "
                        + product.get().name);
                System.out.println("Status: NOT AVAILABLE");
                continue;
            }

            Product p = availableProduct.get();

            // map() extracts the product name
            String name = availableProduct
                    .map(productData -> productData.name)
                    .orElse("Unknown");

            // flatMap() avoids Optional<Optional<Double>>
            Optional<Double> validPromotion =
                    availableProduct
                            .flatMap(productData ->
                                    productData.promotionalPrice)
                            .filter(price ->
                                    price < p.originalPrice);

            double finalPrice =
                    validPromotion.orElse(p.originalPrice);

            System.out.println("\nProduct: " + name);
            System.out.println("Original Price: "
                    + p.originalPrice);

            if (p.promotionalPrice.isPresent()
                    && !validPromotion.isPresent()) {

                System.out.println("Promotional Price: Invalid Offer");

            } else {
                System.out.println("Promotional Price: "
                        + validPromotion
                        .map(String::valueOf)
                        .orElse("Not Available"));
            }

            System.out.println("Final Price: " + finalPrice);
        }
    }
}
