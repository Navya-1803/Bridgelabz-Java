
package FileIO;

import java.io.*;

public class StudentRecordManagement {

    // Append a student record to the file
    public static void addStudent(
            String fileName,
            String studentId,
            String name,
            double marks) throws IOException {

        if (studentId == null || studentId.trim().isEmpty()
                || name == null || name.trim().isEmpty()
                || marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                    "Invalid student details");
        }

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(fileName, true))) {

            writer.write(studentId + "," + name + "," + marks);
            writer.newLine();
        }
    }

    // Read all student records
    public static String readStudents(String fileName)
            throws IOException {

        StringBuilder result = new StringBuilder();

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {
                result.append(line).append("\n");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) throws IOException {

        String fileName = "students.txt";

        addStudent(fileName, "S101", "Rahul", 85);
        addStudent(fileName, "S102", "Priya", 92);

        System.out.println("===== STUDENT RECORDS =====");

        System.out.println(readStudents(fileName));
    }
}
