
import java.util.*;
import java.util.function.*;

public class HospitalAppointmentEligibility {

    static class Patient {
        String patientId;
        String name;
        int age;
        String priority;
        boolean insured;
        double consultationFee;
        double medicalBudget;

        Patient(String patientId, String name, int age,
                String priority, boolean insured,
                double consultationFee, double medicalBudget) {

            if (age < 0 || consultationFee <= 0
                    || medicalBudget < 0) {
                throw new IllegalArgumentException("Invalid patient details");
            }

            this.patientId = patientId;
            this.name = name;
            this.age = age;
            this.priority = priority;
            this.insured = insured;
            this.consultationFee = consultationFee;
            this.medicalBudget = medicalBudget;
        }
    }

    // Custom functional interface
    @FunctionalInterface
    interface EligibilityChecker {
        boolean isEligible(Patient patient);
    }

    public static void main(String[] args) {

        List<Patient> patients = Arrays.asList(
                new Patient("P101", "Arjun", 25, "CRITICAL",
                        false, 1000, 700),

                new Patient("P102", "Riya", 30, "HIGH",
                        true, 1500, 1000),

                new Patient("P103", "Karan", 16, "NORMAL",
                        true, 800, 1000),

                new Patient("P104", "Sneha", 28, "HIGH",
                        true, 2000, 1500),

                new Patient("P105", "Kiran", 35, "NORMAL",
                        true, 2000, 1000),

                new Patient("P106", "Meera", 40, "NORMAL",
                        false, 1000, 1500)
        );

        // Stage 1: Eligibility policy
        EligibilityChecker eligibilityChecker = p ->
                p.priority.equals("CRITICAL")
                        || (p.priority.equals("HIGH") && p.insured)
                        || (p.priority.equals("NORMAL")
                        && p.age > 18 && p.insured);

        // Stage 2: Calculate payable amount
        Function<Patient, Double> payableAmount = p ->
                p.insured
                        ? p.consultationFee * 0.60
                        : p.consultationFee;

        // Stage 3: Check affordability
        BiPredicate<Patient, Double> canAfford =
                (p, amount) -> p.medicalBudget >= amount;

        System.out.println("========== APPOINTMENT REPORT ==========");

        patients.forEach(p -> {

            boolean eligible = eligibilityChecker.isEligible(p);

            if (!eligible) {
                System.out.println(p.patientId + " - " + p.name
                        + " - REJECTED - Reason: Not Eligible");
                return;
            }

            double payable = payableAmount.apply(p);

            if (canAfford.test(p, payable)) {
                System.out.println(p.patientId + " - " + p.name
                        + " - ELIGIBLE - Payable: " + payable);
            } else {
                System.out.println(p.patientId + " - " + p.name
                        + " - REJECTED - Reason: Insufficient Budget");
            }
        });
    }
}
