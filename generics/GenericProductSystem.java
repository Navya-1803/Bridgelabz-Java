
/*
 * Scenario: Online Shopping Product Storage
 *
 * Create a generic Product class that can store different
 * types of product information using a type parameter T.
 */

class Product<T> {

    private int productId;
    private T productDetail;

    Product(int productId, T productDetail) {
        this.productId = productId;
        this.productDetail = productDetail;
    }

    void displayProduct() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Detail: " + productDetail);
        System.out.println();
    }
}

public class GenericProductSystem {

    public static void main(String[] args) {

        Product<String> p1 =
                new Product<>(101, "Laptop");

        Product<Integer> p2 =
                new Product<>(102, 500);

        Product<Double> p3 =
                new Product<>(103, 45999.99);

        p1.displayProduct();
        p2.displayProduct();
        p3.displayProduct();
    }
}
