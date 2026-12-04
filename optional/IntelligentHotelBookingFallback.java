
import java.util.*;
import java.util.stream.*;

public class IntelligentHotelBookingFallback {

    static class Hotel {
        String hotelId;
        String name;
        String city;
        String roomType;
        double price;
        int availableRooms;
        double rating;

        Hotel(String hotelId, String name, String city,
              String roomType, double price,
              int availableRooms, double rating) {

            if (price <= 0 || availableRooms < 0
                    || rating < 0 || rating > 5) {
                throw new IllegalArgumentException(
                        "Invalid hotel details");
            }

            this.hotelId = hotelId;
            this.name = name;
            this.city = city;
            this.roomType = roomType;
            this.price = price;
            this.availableRooms = availableRooms;
            this.rating = rating;
        }
    }

    static class BookingRequest {
        String preferredHotelId;
        String city;
        double maximumBudget;
        double minimumRating;
        String requiredRoomType;

        BookingRequest(String preferredHotelId, String city,
                       double maximumBudget, double minimumRating,
                       String requiredRoomType) {

            this.preferredHotelId = preferredHotelId;
            this.city = city;
            this.maximumBudget = maximumBudget;
            this.minimumRating = minimumRating;
            this.requiredRoomType = requiredRoomType;
        }
    }

    static class HotelRepository {

        private final Map<String, Hotel> hotels =
                new HashMap<>();

        void addHotel(Hotel hotel) {
            hotels.put(hotel.hotelId, hotel);
        }

        Optional<Hotel> findById(String hotelId) {
            return Optional.ofNullable(hotels.get(hotelId));
        }

        List<Hotel> findAll() {
            return new ArrayList<>(hotels.values());
        }
    }

    public static void main(String[] args) {

        HotelRepository repository = new HotelRepository();

        repository.addHotel(new Hotel(
                "H101", "Grand Palace", "Chennai",
                "DELUXE", 6000, 0, 4.8));

        repository.addHotel(new Hotel(
                "H102", "Royal Stay", "Chennai",
                "DELUXE", 4500, 5, 4.5));

        repository.addHotel(new Hotel(
                "H103", "Comfort Inn", "Chennai",
                "DELUXE", 4000, 3, 4.5));

        repository.addHotel(new Hotel(
                "H104", "Sea View", "Mumbai",
                "DELUXE", 3500, 8, 4.9));

        BookingRequest request = new BookingRequest(
                "H101", "Chennai", 5000, 4.0, "DELUXE");

        // Check all customer requirements
        java.util.function.Predicate<Hotel> suitableHotel = hotel ->
                hotel.city.equalsIgnoreCase(request.city)
                        && hotel.price <= request.maximumBudget
                        && hotel.rating >= request.minimumRating
                        && hotel.roomType.equalsIgnoreCase(
                        request.requiredRoomType)
                        && hotel.availableRooms > 0;

        // Check preferred hotel first
        Optional<Hotel> preferredHotel =
                repository.findById(request.preferredHotelId)
                        .filter(suitableHotel);

        if (preferredHotel.isPresent()) {

            System.out.println(
                    "Preferred hotel satisfies all requirements.");

            displayHotel(preferredHotel.get());
            return;
        }

        // Java 8-compatible lazy fallback
        // Alternatives are searched only when preferred hotel is unsuitable
        Optional<Hotel> recommendation =
                preferredHotel.orElseGet(() -> {

                    System.out.println(
                            "\nSearching for alternatives...");

                    return repository.findAll().stream()
                            .filter(suitableHotel)
                            .sorted(
                                    Comparator.comparingDouble(
                                                    (Hotel h) -> h.rating
                                            ).reversed()
                                            .thenComparingDouble(h -> h.price)
                            )
                            .findFirst()
                            .orElse(null);
                });

        System.out.println("========== HOTEL RECOMMENDATION ==========");

        repository.findById(request.preferredHotelId)
                .ifPresent(hotel -> {

                    System.out.println("\nPreferred Hotel: "
                            + hotel.name);

                    if (hotel.availableRooms == 0) {
                        System.out.println("Status: UNAVAILABLE");
                        System.out.println(
                                "Reason: No rooms available.");
                    } else {
                        System.out.println("Status: UNSUITABLE");
                    }
                });

        recommendation.ifPresentOrElse(
                hotel -> {
                    System.out.println("\nRecommended Hotel: "
                            + hotel.name);
                    displayHotel(hotel);
                    System.out.println(
                            "Recommendation Status: ALTERNATIVE FOUND");
                },
                () -> System.out.println(
                        "No suitable hotel found.")
        );
    }

    static void displayHotel(Hotel hotel) {
        System.out.println("City: " + hotel.city);
        System.out.println("Room Type: " + hotel.roomType);
        System.out.println("Price: " + hotel.price);
        System.out.println("Rating: " + hotel.rating);
        System.out.println("Available Rooms: "
                + hotel.availableRooms);
    }
}
