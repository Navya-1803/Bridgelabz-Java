
import java.util.*;
import java.util.stream.*;

public class SupplierContactResolution {

    static class Contact {
        String contactId;
        String name;
        String phone;
        String email;
        String availability;
        int priority;

        Contact(String contactId, String name, String phone,
                String email, String availability, int priority) {

            if (phone == null || !phone.matches("\\d{10}")) {
                throw new IllegalArgumentException(
                        "Phone number must contain 10 digits");
            }

            this.contactId = contactId;
            this.name = name;
            this.phone = phone;
            this.email = email;
            this.availability = availability;
            this.priority = priority;
        }
    }

    static class Supplier {
        String supplierId;
        String name;
        String materialCategory;
        String status;
        Optional<Contact> primaryContact;
        Optional<Contact> secondaryContact;
        double rating;

        Supplier(String supplierId, String name,
                 String materialCategory, String status,
                 Contact primaryContact, Contact secondaryContact,
                 double rating) {

            if (rating < 0 || rating > 5) {
                throw new IllegalArgumentException(
                        "Rating must be between 0 and 5");
            }

            this.supplierId = supplierId;
            this.name = name;
            this.materialCategory = materialCategory;
            this.status = status;

            this.primaryContact =
                    Optional.ofNullable(primaryContact);

            this.secondaryContact =
                    Optional.ofNullable(secondaryContact);

            this.rating = rating;
        }

        // Prefer primary contact, otherwise secondary
        Optional<Contact> getAvailableContact() {

            return primaryContact
                    .filter(c -> c.availability.equals("AVAILABLE"))
                    .orElseGet(() ->
                            secondaryContact.filter(
                                    c -> c.availability.equals("AVAILABLE")));
        }
    }

    static class SupplierRepository {

        private final Map<String, Supplier> suppliers =
                new HashMap<>();

        void addSupplier(Supplier supplier) {
            suppliers.put(supplier.supplierId, supplier);
        }

        Optional<Supplier> findById(String supplierId) {
            return Optional.ofNullable(suppliers.get(supplierId));
        }

        List<Supplier> findAll() {
            return new ArrayList<>(suppliers.values());
        }
    }

    public static void main(String[] args) {

        SupplierRepository repository = new SupplierRepository();

        repository.addSupplier(new Supplier(
                "S101", "ABC Metals", "STEEL", "ACTIVE",
                new Contact("C101", "Rahul", "9876543210",
                        "rahul@example.com", "AVAILABLE", 1),
                new Contact("C102", "Priya", "9876543212",
                        "priya@example.com", "AVAILABLE", 2),
                4.5));

        repository.addSupplier(new Supplier(
                "S102", "Global Steel", "STEEL", "ACTIVE",
                new Contact("C103", "Arjun", "9876543213",
                        "arjun@example.com", "UNAVAILABLE", 1),
                new Contact("C104", "Sneha", "9876543211",
                        "sneha@example.com", "AVAILABLE", 2),
                4.8));

        repository.addSupplier(new Supplier(
                "S103", "Metro Metals", "STEEL", "INACTIVE",
                new Contact("C105", "Kiran", "9876543214",
                        "kiran@example.com", "AVAILABLE", 1),
                null, 4.9));

        repository.addSupplier(new Supplier(
                "S104", "Prime Materials", "STEEL", "ACTIVE",
                null, null, 4.2));

        System.out.println(
                "========== SUPPLIER CONTACT RESOLUTION ==========");

        for (String id : Arrays.asList(
                "S101", "S102", "S103", "S104")) {

            Optional<Supplier> supplier =
                    repository.findById(id);

            if (!supplier.isPresent()) {
                System.out.println("Supplier not found: " + id);
                continue;
            }

            Supplier s = supplier.get();

            System.out.println("\nSupplier: " + s.name);

            // Inactive suppliers must not be considered
            Optional<Supplier> activeSupplier =
                    supplier.filter(
                            value -> value.status.equals("ACTIVE"));

            if (!activeSupplier.isPresent()) {
                System.out.println("Status: SUPPLIER INACTIVE");
                continue;
            }

            Optional<Contact> selectedContact =
                    activeSupplier.flatMap(
                            Supplier::getAvailableContact);

            if (selectedContact.isPresent()) {

                Contact contact = selectedContact.get();

                String contactType =
                        s.primaryContact
                                .filter(c -> c.contactId.equals(
                                        contact.contactId))
                                .isPresent()
                                ? "PRIMARY" : "SECONDARY";

                // map() extracts the phone number
                String phone = selectedContact
                        .map(c -> c.phone)
                        .orElse("Not Available");

                System.out.println("Selected Contact: "
                        + contact.name);

                System.out.println("Contact Type: " + contactType);
                System.out.println("Phone: " + phone);

            } else {

                String fallback = selectedContact
                        .map(c -> c.name)
                        .orElseGet(() ->
                                "No available contact");

                System.out.println("Status: " + fallback.toUpperCase());
            }
        }

        // Find the best ACTIVE supplier in the STEEL category
        Optional<Supplier> bestSupplier =
                repository.findAll().stream()
                        .filter(s -> s.status.equals("ACTIVE"))
                        .filter(s ->
                                s.materialCategory.equals("STEEL"))
                        .filter(s ->
                                s.getAvailableContact().isPresent())
                        .sorted(
                                Comparator.comparingDouble(
                                        (Supplier s) -> s.rating
                                ).reversed()
                        )
                        .findFirst();

        System.out.println("\n========== BEST SUPPLIER ==========");

        bestSupplier.ifPresent(s -> {

            Contact contact = s.getAvailableContact().get();

            System.out.println("Supplier: " + s.name);
            System.out.println("Rating: " + s.rating);
            System.out.println("Selected Contact: " + contact.name);
        });
    }
}
