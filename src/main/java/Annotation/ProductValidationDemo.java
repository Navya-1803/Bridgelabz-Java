
package Annotation;

import java.lang.annotation.*;
import java.lang.reflect.*;

// Custom annotation for positive numerical values
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface PositiveAmount {
}

// Product class
class Product {

    String productName;

    @PositiveAmount
    double price;

    Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }
}

// Generic validation class
class ProductValidator {

    static boolean validate(Object object)
            throws IllegalAccessException {

        Class<?> objectClass = object.getClass();

        Field[] fields = objectClass.getDeclaredFields();

        for (Field field : fields) {

            // Check whether the field has PositiveAmount annotation
            if (field.isAnnotationPresent(PositiveAmount.class)) {

                field.setAccessible(true);

                double value = field.getDouble(object);

                if (value <= 0) {
                    return false;
                }
            }
        }

        return true;
    }
}

public class ProductValidationDemo {

    public static void main(String[] args)
            throws IllegalAccessException {

        Product product1 =
                new Product("Laptop", 75000);

        Product product2 =
                new Product("Mobile", 0);

        Product product3 =
                new Product("Headphones", -500);

        System.out.println("===== PRODUCT VALIDATION =====");

        displayResult(product1);

        displayResult(product2);

        displayResult(product3);
    }

    static void displayResult(Product product)
            throws IllegalAccessException {

        System.out.println("\nProduct: " + product.productName);

        System.out.println("Price: " + product.price);

        if (ProductValidator.validate(product)) {

            System.out.println("Status: VALID PRODUCT");

        } else {

            System.out.println("Status: INVALID PRODUCT");

            System.out.println(
                    "Reason: Price must be positive.");
        }
    }
}
