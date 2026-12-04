
package Multithreading;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RailwayTicketBookingTest {

    @Test
    void testSuccessfulBooking() {

        RailwayTicketBooking.ReservationSystem system =
                new RailwayTicketBooking.ReservationSystem(5);

        assertTrue(system.bookTicket());

        assertEquals(4, system.getAvailableSeats());
    }

    @Test
    void testNoSeatsAvailable() {

        RailwayTicketBooking.ReservationSystem system =
                new RailwayTicketBooking.ReservationSystem(0);

        assertFalse(system.bookTicket());

        assertEquals(0, system.getAvailableSeats());
    }

    @Test
    void testConcurrentBooking() throws InterruptedException {

        RailwayTicketBooking.ReservationSystem system =
                new RailwayTicketBooking.ReservationSystem(5);

        int customerCount = 10;

        Thread[] customers = new Thread[customerCount];

        java.util.concurrent.atomic.AtomicInteger successfulBookings =
                new java.util.concurrent.atomic.AtomicInteger(0);

        for (int i = 0; i < customerCount; i++) {

            customers[i] = new Thread(() -> {

                if (system.bookTicket()) {
                    successfulBookings.incrementAndGet();
                }
            });

            customers[i].start();
        }

        for (Thread customer : customers) {
            customer.join();
        }

        assertEquals(5, successfulBookings.get());
        assertEquals(0, system.getAvailableSeats());
    }

    @Test
    void testInvalidSeatCount() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new RailwayTicketBooking.ReservationSystem(-1)
        );
    }
}
