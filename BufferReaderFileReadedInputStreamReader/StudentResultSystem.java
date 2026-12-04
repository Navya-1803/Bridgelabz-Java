import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/*
 * Scenario: Student Result Processing System
 *
 * A college wants to accept student details and marks
 * through keyboard input and generate a result report.
 *
 * Requirements:
 * 1. InputStreamReader converts byte input into character input.
 * 2. BufferedReader reads the input efficiently.
 * 3. Accept student name, roll number and three subject marks.
 * 4. Calculate total marks and percentage.
 * 5. Assign grades based on the percentage.
 * 6. Display the complete result.
 * 7. Handle IOException.
 */

public class StudentResultSystem {

    public static void main(String[] args) {

        try {

            // Connect keyboard input to a character stream.
            InputStreamReader input =
                    new InputStreamReader(System.in);

            // BufferedReader reads input efficiently.
            BufferedReader br = new BufferedReader(input);

            System.out.print("Enter Student Name: ");
            String name = br.readLine();

            System.out.print("Enter Roll Number: ");
            int rollNumber = Integer.parseInt(br.readLine());

            System.out.print("Enter Java Marks: ");
            int javaMarks = Integer.parseInt(br.readLine());

            System.out.print("Enter Python Marks: ");
            int pythonMarks = Integer.parseInt(br.readLine());

            System.out.print("Enter SQL Marks: ");
            int sqlMarks = Integer.parseInt(br.readLine());

            // Calculate total and percentage.
            int total = javaMarks + pythonMarks + sqlMarks;

            double percentage = total / 3.0;

            String grade;

            // Determine grade based on percentage.
            if (percentage >= 90) {
                grade = "A";
            } else if (percentage >= 75) {
                grade = "B";
            } else if (percentage >= 60) {
                grade = "C";
            } else {
                grade = "D";
            }

            // Display student result.
            System.out.println("\n===== STUDENT RESULT =====");

            System.out.println("Student Name: " + name);
            System.out.println("Roll Number: " + rollNumber);
            System.out.println("Java Marks: " + javaMarks);
            System.out.println("Python Marks: " + pythonMarks);
            System.out.println("SQL Marks: " + sqlMarks);

            System.out.println("Total Marks: " + total + "/300");
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);

        } catch (IOException e) {

            System.out.println("Error while reading input: "
                    + e.getMessage());
        }
    }
}