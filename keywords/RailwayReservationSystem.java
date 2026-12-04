/*
 * Scenario: Railway Ticket Booking System
 *
 * Multiple passengers attempt to book railway tickets simultaneously.
 *
 * Requirements:
 * 1. availableSeats is static and shared by all booking threads.
 * 2. trainName is final and cannot be reassigned.
 * 3. bookingOpen is volatile to ensure visibility of updates
 *    between threads.
 * 4. bookTicket() is synchronized to prevent multiple threads
 *    from modifying seat availability simultaneously.
 * 5. Multiple passenger threads attempt to book tickets.
 */

class Train {

    static int availableSeats = 5;

    final String trainName = "Chennai Express";

    // Volatile ensures changes are visible across threads.
    volatile boolean bookingOpen = true;

    // Only one thread can execute this method at a time.
    synchronized void bookTicket(String passengerName) {

        if (!bookingOpen) {
            System.out.println("Booking is closed for " + passengerName);
            return;
        }

        if (availableSeats > 0) {

            availableSeats--;

            System.out.println(passengerName +
                    " successfully booked a ticket.");

            System.out.println("Remaining Seats: " + availableSeats);

            if (availableSeats == 0) {
                bookingOpen = false;
            }

        } else {
            System.out.println("No seats available for " + passengerName);
        }
    }
}

// Passenger thread.
class Passenger extends Thread {

    Train train;
    String passengerName;

    Passenger(Train train, String passengerName) {
        this.train = train;
        this.passengerName = passengerName;
    }

    @Override
    public void run() {
        train.bookTicket(passengerName);
    }
}

public class RailwayReservationSystem {

    public static void main(String[] args) {

        Train train = new Train();

        System.out.println("Train: " + train.trainName);
        System.out.println("Available Seats: " + Train.availableSeats);

        // Creating multiple passenger threads.
        Passenger p1 = new Passenger(train, "Rahul");
        Passenger p2 = new Passenger(train, "Priya");
        Passenger p3 = new Passenger(train, "Amit");
        Passenger p4 = new Passenger(train, "Sneha");
        Passenger p5 = new Passenger(train, "Karan");
        Passenger p6 = new Passenger(train, "Riya");
        Passenger p7 = new Passenger(train, "Arjun");

        // Starting all passenger threads.
        p1.start();
        p2.start();
        p3.start();
        p4.start();
        p5.start();
        p6.start();
        p7.start();
    }
}