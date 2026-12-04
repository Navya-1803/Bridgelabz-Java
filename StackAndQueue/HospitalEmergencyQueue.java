import java.util.PriorityQueue;
import java.util.Comparator;

/*
 * Scenario: Hospital Emergency Patient Management System
 *
 * A hospital treats patients based on emergency priority.
 *
 * Requirements:
 * 1. Create a Patient class with ID, name and priority.
 * 2. Use PriorityQueue to manage patients.
 * 3. Priority 1 represents Critical patients.
 * 4. Priority 2 represents Moderate patients.
 * 5. Priority 3 represents Low-priority patients.
 * 6. If priorities are equal, earlier arrivals are treated first.
 * 7. Display patients according to treatment order.
 */

class Patient {

    int patientId;
    String patientName;
    int priority;
    int arrivalOrder;

    Patient(int patientId, String patientName,
            int priority, int arrivalOrder) {

        this.patientId = patientId;
        this.patientName = patientName;
        this.priority = priority;
        this.arrivalOrder = arrivalOrder;
    }
}

public class HospitalEmergencyQueue {

    public static void main(String[] args) {

        // Sort first by priority, then by arrival order.
        PriorityQueue<Patient> patients = new PriorityQueue<>(
                Comparator.comparingInt((Patient p) -> p.priority)
                        .thenComparingInt(p -> p.arrivalOrder)
        );

        // Add patients to the priority queue.
        patients.offer(new Patient(101, "Rahul", 2, 1));
        patients.offer(new Patient(102, "Priya", 1, 2));
        patients.offer(new Patient(103, "Amit", 3, 3));
        patients.offer(new Patient(104, "Sneha", 1, 4));
        patients.offer(new Patient(105, "Karan", 2, 5));

        System.out.println("===== PATIENT TREATMENT ORDER =====");

        // Treat patients according to their priority.
        while (!patients.isEmpty()) {

            Patient patient = patients.poll();

            System.out.println(
                    "Patient ID: " + patient.patientId
                            + " | Name: " + patient.patientName
                            + " | Priority: " + patient.priority
            );
        }
    }
}