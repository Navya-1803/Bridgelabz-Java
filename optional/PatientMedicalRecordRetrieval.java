
import java.util.*;

public class PatientMedicalRecordRetrieval {

    static class MedicalRecord {
        String latestDiagnosis;
        String doctorName;

        MedicalRecord(String latestDiagnosis, String doctorName) {
            this.latestDiagnosis = latestDiagnosis;
            this.doctorName = doctorName;
        }
    }

    static class Patient {
        String patientId;
        String name;
        int age;
        MedicalRecord medicalRecord;

        Patient(String patientId, String name, int age,
                MedicalRecord medicalRecord) {

            if (patientId == null || patientId.trim().isEmpty()
                    || age < 0) {
                throw new IllegalArgumentException(
                        "Invalid patient details");
            }

            this.patientId = patientId;
            this.name = name;
            this.age = age;
            this.medicalRecord = medicalRecord;
        }
    }

    static class PatientNotFoundException
            extends RuntimeException {

        PatientNotFoundException(String message) {
            super(message);
        }
    }

    static class PatientRepository {

        private final Map<String, Patient> patients =
                new HashMap<>();

        void addPatient(Patient patient) {
            patients.put(patient.patientId, patient);
        }

        Optional<Patient> findByPatientId(String patientId) {
            return Optional.ofNullable(patients.get(patientId));
        }

        // Throws an exception only when the patient is missing
        Patient getPatientOrThrow(String patientId) {
            return findByPatientId(patientId)
                    .orElseThrow(() ->
                            new PatientNotFoundException(
                                    "Patient not found."));
        }
    }

    public static void main(String[] args) {

        PatientRepository repository = new PatientRepository();

        repository.addPatient(new Patient(
                "P101", "Rahul", 25,
                new MedicalRecord("Diabetes", "Dr. Sharma")));

        repository.addPatient(new Patient(
                "P102", "Sneha", 16,
                new MedicalRecord("Fever", "Dr. Mehta")));

        repository.addPatient(new Patient(
                "P103", "Arjun", 45, null));

        repository.addPatient(new Patient(
                "P104", "Kiran", 32,
                new MedicalRecord("Hypertension", "Dr. Kumar")));

        List<String> searchIds =
                Arrays.asList("P101", "P102", "P103", "P105");

        System.out.println("========== MEDICAL RECORD SEARCH ==========");

        for (String id : searchIds) {

            System.out.println("\nPatient ID: " + id);

            try {
                Patient patient = repository.getPatientOrThrow(id);

                System.out.println("Name: " + patient.name);

                // Filter patients above 18 years
                Optional<Patient> adultPatient =
                        Optional.of(patient)
                                .filter(p -> p.age > 18);

                if (!adultPatient.isPresent()) {
                    System.out.println("Status: FILTERED");
                    System.out.println(
                            "Reason: Patient is below 18 years.");
                    continue;
                }

                // Navigate from Patient to MedicalRecord to Diagnosis
                String diagnosis = adultPatient
                        .map(p -> p.medicalRecord)
                        .map(record -> record.latestDiagnosis)
                        .orElse("Diagnosis not available");

                System.out.println("Diagnosis: " + diagnosis);

                if (adultPatient
                        .map(p -> p.medicalRecord)
                        .isPresent()) {

                    System.out.println("Status: RECORD FOUND");

                } else {
                    System.out.println("Status: PATIENT FOUND");
                }

            } catch (PatientNotFoundException e) {

                System.out.println("Status: ERROR");
                System.out.println("Reason: " + e.getMessage());
            }
        }
    }
}
