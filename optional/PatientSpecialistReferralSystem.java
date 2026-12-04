
import java.util.*;
import java.util.stream.*;

public class PatientSpecialistReferralSystem {

    static class MedicalRecord {
        String previousSpecialization;

        MedicalRecord(String previousSpecialization) {
            this.previousSpecialization = previousSpecialization;
        }
    }

    static class Patient {
        String patientId;
        String name;
        String requiredSpecialization;
        String preferredBranchId;
        double maximumTravelDistance;
        String insuranceProvider;
        Optional<MedicalRecord> medicalRecord;

        Patient(String patientId, String name,
                String requiredSpecialization,
                String preferredBranchId,
                double maximumTravelDistance,
                String insuranceProvider,
                MedicalRecord medicalRecord) {

            if (maximumTravelDistance < 0) {
                throw new IllegalArgumentException(
                        "Invalid travel distance");
            }

            this.patientId = patientId;
            this.name = name;
            this.requiredSpecialization = requiredSpecialization;
            this.preferredBranchId = preferredBranchId;
            this.maximumTravelDistance = maximumTravelDistance;
            this.insuranceProvider = insuranceProvider;
            this.medicalRecord =
                    Optional.ofNullable(medicalRecord);
        }

        // Medical history is optional.
        // Use the patient's stated specialization if absent.
        String getSpecialization() {
            return medicalRecord
                    .map(record -> record.previousSpecialization)
                    .filter(s -> s != null && !s.trim().isEmpty())
                    .orElse(requiredSpecialization);
        }
    }

    static class Specialist {
        String specialistId;
        String name;
        String specialization;
        String branchId;
        int experience;
        double fee;
        boolean available;
        Set<String> acceptedInsurers;
        OptionalInt appointmentSlot;

        Specialist(String specialistId, String name,
                   String specialization, String branchId,
                   int experience, double fee,
                   boolean available,
                   Set<String> acceptedInsurers,
                   Integer appointmentSlot) {

            if (experience < 0 || fee < 0) {
                throw new IllegalArgumentException(
                        "Invalid specialist details");
            }

            this.specialistId = specialistId;
            this.name = name;
            this.specialization = specialization;
            this.branchId = branchId;
            this.experience = experience;
            this.fee = fee;
            this.available = available;
            this.acceptedInsurers = acceptedInsurers;

            this.appointmentSlot = appointmentSlot == null
                    ? OptionalInt.empty()
                    : OptionalInt.of(appointmentSlot);
        }
    }

    static class HospitalBranch {
        String branchId;
        String name;
        double distance;
        List<Specialist> specialists;

        HospitalBranch(String branchId, String name,
                       double distance,
                       List<Specialist> specialists) {

            if (distance < 0) {
                throw new IllegalArgumentException(
                        "Invalid branch distance");
            }

            this.branchId = branchId;
            this.name = name;
            this.distance = distance;
            this.specialists = specialists;
        }
    }

    static class Referral {
        Patient patient;
        HospitalBranch branch;
        Specialist specialist;
        String status;

        Referral(Patient patient, HospitalBranch branch,
                 Specialist specialist, String status) {

            this.patient = patient;
            this.branch = branch;
            this.specialist = specialist;
            this.status = status;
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

            if (patients.containsKey(patient.patientId)) {
                throw new IllegalArgumentException(
                        "Duplicate patient ID");
            }

            patients.put(patient.patientId, patient);
        }

        Optional<Patient> findById(String patientId) {
            return Optional.ofNullable(patients.get(patientId));
        }

        Patient getPatientOrThrow(String patientId) {
            return findById(patientId)
                    .orElseThrow(() ->
                            new PatientNotFoundException(
                                    "Patient not found: " + patientId));
        }
    }

    static class BranchRepository {

        private final Map<String, HospitalBranch> branches =
                new HashMap<>();

        void addBranch(HospitalBranch branch) {
            branches.put(branch.branchId, branch);
        }

        Optional<HospitalBranch> findById(String branchId) {
            return Optional.ofNullable(branches.get(branchId));
        }

        List<HospitalBranch> findAll() {
            return new ArrayList<>(branches.values());
        }
    }

    static class SpecialistResolver {

        private final BranchRepository branchRepository;

        SpecialistResolver(BranchRepository branchRepository) {
            this.branchRepository = branchRepository;
        }

        // Check whether a specialist satisfies all patient requirements
        boolean isSuitable(Patient patient, Specialist specialist) {

            return specialist.specialization.equalsIgnoreCase(
                    patient.getSpecialization())
                    && specialist.available
                    && specialist.acceptedInsurers.contains(
                    patient.insuranceProvider)
                    && specialist.appointmentSlot.isPresent();
        }

        // Find the best specialist in one branch
        Optional<Specialist> findInBranch(
                Patient patient, HospitalBranch branch) {

            return Optional.of(branch)
                    .filter(b -> b.distance
                            <= patient.maximumTravelDistance)
                    .map(b -> b.specialists)
                    .flatMap(specialists ->
                            specialists.stream()
                                    .filter(s -> isSuitable(
                                            patient, s))
                                    .sorted(
                                            Comparator.comparingInt(
                                                            (Specialist s) ->
                                                                    s.experience
                                                    ).reversed()
                                                    .thenComparingDouble(
                                                            s -> s.fee)
                                    )
                                    .findFirst());
        }

        // Preferred branch must be searched first
        Optional<Referral> resolve(Patient patient) {

            Optional<HospitalBranch> preferredBranch =
                    branchRepository.findById(
                            patient.preferredBranchId);

            Optional<Referral> preferredReferral =
                    preferredBranch
                            .filter(branch -> branch.distance
                                    <= patient.maximumTravelDistance)
                            .flatMap(branch ->
                                    findInBranch(patient, branch)
                                            .map(specialist ->
                                                    new Referral(
                                                            patient,
                                                            branch,
                                                            specialist,
                                                            "PREFERRED BRANCH SUCCESS"
                                                    )));

            // Lazy alternative search
            return preferredReferral.orElseGet(() -> {

                Optional<Referral> alternative =
                        branchRepository.findAll().stream()
                                .filter(branch ->
                                        !branch.branchId.equals(
                                                patient.preferredBranchId))
                                .filter(branch ->
                                        branch.distance
                                                <= patient.maximumTravelDistance)
                                .sorted(Comparator.comparingDouble(
                                        branch -> branch.distance))
                                .map(branch ->
                                        findInBranch(patient, branch)
                                                .map(specialist ->
                                                        new Referral(
                                                                patient,
                                                                branch,
                                                                specialist,
                                                                "ALTERNATIVE BRANCH SUCCESS"
                                                        )))
                                .filter(Optional::isPresent)
                                .map(Optional::get)
                                .findFirst();

                return alternative.orElse(null);
            });
        }
    }

    public static void main(String[] args) {

        PatientRepository patientRepository =
                new PatientRepository();

        BranchRepository branchRepository =
                new BranchRepository();

        // Create patients
        patientRepository.addPatient(new Patient(
                "P101", "Rahul", "CARDIOLOGY",
                "B101", 30, "HealthPlus",
                new MedicalRecord("CARDIOLOGY")));

        // Medical history is missing for Priya.
        // Her stated specialization will be used.
        patientRepository.addPatient(new Patient(
                "P102", "Priya", "NEUROLOGY",
                "B102", 50, "CareSecure", null));

        patientRepository.addPatient(new Patient(
                "P103", "Arjun", "ORTHOPEDICS",
                "B103", 20, "HealthPlus",
                new MedicalRecord("ORTHOPEDICS")));

        Set<String> healthPlus =
                new HashSet<>(Arrays.asList("HealthPlus"));

        Set<String> careSecure =
                new HashSet<>(Arrays.asList("CareSecure"));

        // Create specialists
        Specialist sp101 = new Specialist(
                "SP101", "Dr. Kumar", "CARDIOLOGY",
                "B101", 15, 1000,
                true, healthPlus, 101);

        Specialist sp102 = new Specialist(
                "SP102", "Dr. Meera", "NEUROLOGY",
                "B102", 12, 1500,
                false, careSecure, null);

        Specialist sp103 = new Specialist(
                "SP103", "Dr. Arun", "NEUROLOGY",
                "B104", 18, 1200,
                true, careSecure, 201);

        Specialist sp104 = new Specialist(
                "SP104", "Dr. Ravi", "ORTHOPEDICS",
                "B104", 10, 800,
                true, healthPlus, 301);

        // Create hospital branches
        branchRepository.addBranch(new HospitalBranch(
                "B101", "Chennai Central", 5,
                Arrays.asList(sp101)));

        branchRepository.addBranch(new HospitalBranch(
                "B102", "Chennai North", 8,
                Arrays.asList(sp102)));

        branchRepository.addBranch(new HospitalBranch(
                "B103", "Chennai South", 10,
                Collections.emptyList()));

        branchRepository.addBranch(new HospitalBranch(
                "B104", "Chennai West", 25,
                Arrays.asList(sp103, sp104)));

        SpecialistResolver resolver =
                new SpecialistResolver(branchRepository);

        List<Referral> referrals = new ArrayList<>();

        long preferredCount = 0;
        long alternativeCount = 0;
        long manualCount = 0;

        System.out.println(
                "========== SPECIALIST REFERRAL REPORT ==========");

        List<String> patientIds =
                Arrays.asList("P101", "P102", "P103");

        for (String patientId : patientIds) {

            Patient patient =
                    patientRepository.getPatientOrThrow(patientId);

            System.out.println("\nPatient: " + patient.name);

            System.out.println("Required Specialization: "
                    + patient.getSpecialization());

            Optional<HospitalBranch> preferred =
                    branchRepository.findById(
                            patient.preferredBranchId);

            System.out.println("Preferred Branch: "
                    + preferred.map(b -> b.name)
                    .orElse("Not Available"));

            Optional<Referral> referral =
                    Optional.ofNullable(resolver.resolve(patient));

            if (!referral.isPresent()) {

                manualCount++;

                System.out.println(
                        "Referral Status: MANUAL REVIEW REQUIRED");

                System.out.println(
                        "Reason: No suitable specialist found within travel limit.");

                System.out.println("--------------------------------------------");
                continue;
            }

            Referral selected = referral.get();

            referrals.add(selected);

            if (selected.status.equals("PREFERRED BRANCH SUCCESS")) {
                preferredCount++;
            } else {
                alternativeCount++;

                System.out.println(
                        "Preferred Branch Status: NO AVAILABLE SPECIALIST");

                System.out.println(
                        "Searching Alternative Branches...");
            }

            Specialist specialist = selected.specialist;

            System.out.println("Selected Branch: "
                    + selected.branch.name);

            System.out.println("Selected Specialist: "
                    + specialist.name);

            System.out.println("Experience: "
                    + specialist.experience + " Years");

            System.out.println("Consultation Fee: "
                    + specialist.fee);

            // OptionalInt safely stores the appointment slot
            System.out.println("Appointment Slot: "
                    + specialist.appointmentSlot
                    .orElse(-1));

            System.out.println("Referral Status: "
                    + selected.status);

            System.out.println("--------------------------------------------");
        }

        // Analytics
        int totalPatients = patientIds.size();

        double averageExperience = referrals.stream()
                .mapToInt(r -> r.specialist.experience)
                .average()
                .orElse(0);

        double totalFees = referrals.stream()
                .map(r -> r.specialist.fee)
                .reduce(0.0, Double::sum);

        Map<String, Long> branchWiseAllocation =
                referrals.stream()
                        .collect(Collectors.groupingBy(
                                r -> r.branch.name,
                                Collectors.counting()
                        ));

        System.out.println(
                "\n========== REFERRAL ANALYTICS ==========");

        System.out.println("Total Patients: " + totalPatients);

        System.out.println("Preferred Branch Referrals: "
                + preferredCount);

        System.out.println("Alternative Branch Referrals: "
                + alternativeCount);

        System.out.println("Manual Referrals: " + manualCount);

        System.out.println("Average Specialist Experience: "
                + averageExperience + " Years");

        System.out.println("Total Consultation Fees: "
                + totalFees);

        System.out.println("Branch-wise Allocation: "
                + branchWiseAllocation);
    }
}
