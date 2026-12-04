
package TDD;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MovieTicketBookingTest {

    @Test
    void testInitialAvailableSeats() {

        MovieTicketBooking booking =
                new MovieTicketBooking(10);

        assertEquals(10, booking.getAvailableSeats());
    }

    @Test
    void testBookSeat() {

        MovieTicketBooking booking =
                new MovieTicketBooking(10);

        assertTrue(booking.bookSeat(3));

        assertTrue(booking.isBooked(3));

        assertEquals(9, booking.getAvailableSeats());
    }

    @Test
    void testDuplicateBooking() {

        MovieTicketBooking booking =
                new MovieTicketBooking(10);

        assertTrue(booking.bookSeat(3));

        assertFalse(booking.bookSeat(3));

        assertEquals(9, booking.getAvailableSeats());
    }

    @Test
    void testCancelBooking() {

        MovieTicketBooking booking =
                new MovieTicketBooking(10);

        booking.bookSeat(3);

        assertTrue(booking.cancelBooking(3));

        assertFalse(booking.isBooked(3));

        assertEquals(10, booking.getAvailableSeats());
    }

    @Test
    void testCancelUnbookedSeat() {

        MovieTicketBooking booking =
                new MovieTicketBooking(10);

        assertFalse(booking.cancelBooking(3));
    }

    @Test
    void testInvalidSeatNumber() {

        MovieTicketBooking booking =
                new MovieTicketBooking(10);

        assertThrows(
                IllegalArgumentException.class,
                () -> booking.bookSeat(15)
        );
    }

    @Test
    void testInvalidTotalSeats() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new MovieTicketBooking(0)
        );
    }
}
