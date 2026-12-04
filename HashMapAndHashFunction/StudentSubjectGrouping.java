import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;

/*
 * Scenario: Student Subject Performance Grouping
 *
 * A college wants to group students based on their enrolled subjects.
 *
 * Requirements:
 * 1. Use subject as the HashMap key.
 * 2. Use an ArrayList of student names as the value.
 * 3. Group students belonging to the same subject.
 * 4. Display subject-wise student lists.
 */

public class StudentSubjectGrouping {

    public static void main(String[] args) {

        HashMap<String, List<String>> subjectMap = new HashMap<>();

        // Add student to a particular subject.
        addStudent(subjectMap, "Java", "Rahul");
        addStudent(subjectMap, "Java", "Priya");

        addStudent(subjectMap, "Python", "Amit");
        addStudent(subjectMap, "Python", "Rahul");

        addStudent(subjectMap, "SQL", "Priya");
        addStudent(subjectMap, "SQL", "Amit");

        System.out.println("Subject-wise Student Details:");

        for (Map.Entry<String, List<String>> entry : subjectMap.entrySet()) {

            System.out.println("\nSubject: " + entry.getKey());

            System.out.println("Students: " + entry.getValue());
        }
    }

    static void addStudent(
            HashMap<String, List<String>> map,
            String subject,
            String student) {

        // Create a new list if the subject does not exist.
        map.putIfAbsent(subject, new ArrayList<>());

        // Add student to the subject list.
        map.get(subject).add(student);
    }
}