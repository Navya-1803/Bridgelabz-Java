
package Multithreading;

import java.util.concurrent.atomic.AtomicInteger;

public class RailwayTicketBooking {

    static class ReservationSystem {

        private final AtomicInteger availableSeats;

        ReservationSystem(int totalSeats) {

            if (totalSeats < 0) {
                throw new IllegalArgumentException(
                        "Seat count cannot be negative");
            }

            availableSeats = new AtomicInteger(totalSeats);
        }

        // Atomically reserve one seat
        public boolean bookTicket() {

            while (true) {

                int currentSeats = availableSeats.get();

                if (currentSeats <= 0) {
                    return false;
                }

                // Update only if the value has not changed
                if (availableSeats.compareAndSet(
                        currentSeats, currentSeats - 1)) {

                    return true;
                }
            }
        }

        public int getAvailableSeats() {
            return availableSeats.get();
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        ReservationSystem system =
                new ReservationSystem(5);

        Thread[] customers = new Thread[8];

        System.out.println("===== RAILWAY RESERVATION =====");

        for (int i = 0; i < customers.length; i++) {

            final int customerId = i + 1;

            customers[i] = new Thread(() -> {

                boolean booked = system.bookTicket();

                System.out.println(
                        "Customer " + customerId
                                + (booked
                                ? " - Ticket Booked"
                                : " - Booking Failed"));
            });

            customers[i].start();
        }

        for (Thread customer : customers) {
            customer.join();
        }

        System.out.println("Available Seats: "
                + system.getAvailableSeats());
    }
}
