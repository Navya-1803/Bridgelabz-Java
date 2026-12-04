
import java.util.*;

public class StudentScholarshipEligibility {

    static class Student {
        String studentId;
        String name;
        int semester;
        OptionalDouble cgpa;
        OptionalDouble attendance;
        OptionalDouble familyIncome;

        Student(String studentId, String name, int semester,
                Double cgpa, Double attendance, Double familyIncome) {

            this.studentId = studentId;
            this.name = name;
            this.semester = semester;

            if (cgpa != null && (cgpa < 0 || cgpa > 10)) {
                throw new IllegalArgumentException("Invalid CGPA");
            }

            if (attendance != null
                    && (attendance < 0 || attendance > 100)) {
                throw new IllegalArgumentException(
                        "Invalid attendance");
            }

            if (familyIncome != null && familyIncome < 0) {
                throw new IllegalArgumentException(
                        "Invalid family income");
            }

            this.cgpa = cgpa == null
                    ? OptionalDouble.empty()
                    : OptionalDouble.of(cgpa);

            this.attendance = attendance == null
                    ? OptionalDouble.empty()
                    : OptionalDouble.of(attendance);

            this.familyIncome = familyIncome == null
                    ? OptionalDouble.empty()
                    : OptionalDouble.of(familyIncome);
        }
    }

    static class StudentRepository {

        private final Map<String, Student> students =
                new HashMap<>();

        void addStudent(Student student) {
            students.put(student.studentId, student);
        }

        Optional<Student> findById(String studentId) {
            return Optional.ofNullable(students.get(studentId));
        }
    }

    public static void main(String[] args) {

        StudentRepository repository = new StudentRepository();

        repository.addStudent(new Student(
                "S101", "Rahul", 6, 9.2, 92.0, 300000.0));

        repository.addStudent(new Student(
                "S102", "Priya", 6, 8.1, 95.0, 250000.0));

        repository.addStudent(new Student(
                "S103", "Arjun", 6, 9.0, null, 200000.0));

        repository.addStudent(new Student(
                "S104", "Sneha", 6, 8.9, 90.0, 600000.0));

        repository.addStudent(new Student(
                "S105", "Kiran", 6, null, 90.0, 300000.0));

        List<String> studentIds =
                Arrays.asList("S101", "S102", "S103", "S104", "S105");

        System.out.println("========== SCHOLARSHIP EVALUATION ==========");

        for (String id : studentIds) {

            Optional<Student> optionalStudent =
                    repository.findById(id);

            optionalStudent.ifPresent(student -> {

                System.out.println("\nStudent: " + student.name);

                // Distinguish incomplete records first
                if (!student.cgpa.isPresent()
                        || !student.attendance.isPresent()
                        || !student.familyIncome.isPresent()) {

                    System.out.println("Result: RECORD INCOMPLETE");

                    if (!student.cgpa.isPresent()) {
                        System.out.println("Reason: CGPA unavailable");
                    } else if (!student.attendance.isPresent()) {
                        System.out.println(
                                "Reason: Attendance information unavailable");
                    } else {
                        System.out.println(
                                "Reason: Family income unavailable");
                    }

                    return;
                }

                double cgpa = student.cgpa.orElse(0);
                double attendance = student.attendance.orElse(0);
                double income = student.familyIncome.orElse(0);

                System.out.println("CGPA: " + cgpa);
                System.out.println("Attendance: " + attendance + "%");
                System.out.println("Annual Income: " + income);

                // Check each scholarship condition
                Optional<Student> eligible =
                        Optional.of(student)
                                .filter(s -> s.cgpa
                                        .filter(v -> v >= 8.5)
                                        .isPresent())
                                .filter(s -> s.attendance
                                        .filter(v -> v >= 85)
                                        .isPresent())
                                .filter(s -> s.familyIncome
                                        .filter(v -> v < 500000)
                                        .isPresent());

                if (eligible.isPresent()) {

                    System.out.println(
                            "Result: SCHOLARSHIP ELIGIBLE");

                } else {

                    System.out.println("Result: NOT ELIGIBLE");

                    if (cgpa < 8.5) {
                        System.out.println(
                                "Reason: CGPA below 8.5");
                    } else if (attendance < 85) {
                        System.out.println(
                                "Reason: Attendance below 85%");
                    } else {
                        System.out.println(
                                "Reason: Family income exceeds eligibility limit");
                    }
                }
            });
        }
    }
}
