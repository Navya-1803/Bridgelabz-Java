import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
 * Scenario: Student Marks Processing
 *
 * A college provides 5 bonus marks to students
 * who score at least 60.
 *
 * Requirements:
 * 1. Store marks in a List.
 * 2. Filter marks greater than or equal to 60.
 * 3. Add 5 bonus marks using map().
 * 4. Collect updated marks into a new List.
 * 5. Display the final marks.
 */

public class StudentMarksProcessing {

    public static void main(String[] args) {

        List<Integer> marks = Arrays.asList(
                45, 65, 80, 55, 90, 70
        );

        // Filter eligible students and add bonus marks.
        List<Integer> updatedMarks = marks.stream()
                .filter(mark -> mark >= 60)
                .map(mark -> mark + 5)
                .collect(Collectors.toList());

        System.out.println("Updated Student Marks:");

        updatedMarks.forEach(System.out::println);
    }
}