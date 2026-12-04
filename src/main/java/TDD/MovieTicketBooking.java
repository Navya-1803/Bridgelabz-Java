
package TDD;

import java.util.*;

public class MovieTicketBooking {

    private final int totalSeats;

    private final Set<Integer> bookedSeats =
            new HashSet<>();

    public MovieTicketBooking(int totalSeats) {

        if (totalSeats <= 0) {
            throw new IllegalArgumentException(
                    "Total seats must be positive");
        }

        this.totalSeats = totalSeats;
    }

    public boolean bookSeat(int seatNumber) {

        validateSeat(seatNumber);

        return bookedSeats.add(seatNumber);
    }

    public boolean cancelBooking(int seatNumber) {

        validateSeat(seatNumber);

        return bookedSeats.remove(seatNumber);
    }

    public int getAvailableSeats() {
        return totalSeats - bookedSeats.size();
    }

    public boolean isBooked(int seatNumber) {

        validateSeat(seatNumber);

        return bookedSeats.contains(seatNumber);
    }

    private void validateSeat(int seatNumber) {

        if (seatNumber < 1 || seatNumber > totalSeats) {
            throw new IllegalArgumentException(
                    "Invalid seat number");
        }
    }
}
