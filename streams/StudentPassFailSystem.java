import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 * Scenario: Student Pass/Fail Classification
 *
 * A college wants to separate students based on examination marks.
 *
 * Requirements:
 * 1. Store student marks in a List.
 * 2. Use partitioningBy() to divide marks into two groups.
 * 3. Marks >= 40 represent Passed.
 * 4. Marks < 40 represent Failed.
 * 5. Display both categories.
 */

public class StudentPassFailSystem {

    public static void main(String[] args) {

        List<Integer> marks = Arrays.asList(
                85, 35, 60, 25, 90, 45, 30, 70
        );

        // Divide marks into passed and failed groups.
        Map<Boolean, List<Integer>> result = marks.stream()
                .collect(Collectors.partitioningBy(
                        mark -> mark >= 40
                ));

        System.out.println("Passed Students: " + result.get(true));

        System.out.println("Failed Students: " + result.get(false));
    }
}