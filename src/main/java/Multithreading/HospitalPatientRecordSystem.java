
package Multithreading;

import java.util.*;
import java.util.concurrent.locks.*;

public class HospitalPatientRecordSystem {

    static class PatientRecord {

        private final Map<String, String> records =
                new HashMap<>();

        private final ReentrantReadWriteLock lock =
                new ReentrantReadWriteLock();

        // Write operation
        public void addPatient(String patientId, String name) {

            lock.writeLock().lock();

            try {

                if (patientId == null || patientId.trim().isEmpty()
                        || name == null || name.trim().isEmpty()) {

                    throw new IllegalArgumentException(
                            "Invalid patient details");
                }

                records.put(patientId, name);

            } finally {

                lock.writeLock().unlock();
            }
        }

        // Read operation
        public String getPatient(String patientId) {

            lock.readLock().lock();

            try {

                return records.get(patientId);

            } finally {

                lock.readLock().unlock();
            }
        }

        public int getRecordCount() {

            lock.readLock().lock();

            try {

                return records.size();

            } finally {

                lock.readLock().unlock();
            }
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        PatientRecord record = new PatientRecord();

        record.addPatient("P101", "Rahul");
        record.addPatient("P102", "Priya");

        Runnable readTask = () -> {

            String patient = record.getPatient("P101");

            System.out.println(
                    Thread.currentThread().getName()
                            + " Read Patient: " + patient);
        };

        Thread doctor1 = new Thread(readTask, "Doctor-1");
        Thread doctor2 = new Thread(readTask, "Doctor-2");
        Thread doctor3 = new Thread(readTask, "Doctor-3");

        doctor1.start();
        doctor2.start();
        doctor3.start();

        doctor1.join();
        doctor2.join();
        doctor3.join();

        System.out.println("Total Patient Records: "
                + record.getRecordCount());
    }
}
