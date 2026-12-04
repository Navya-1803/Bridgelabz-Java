
/*
 * Scenario: Student Record Management
 *
 * Create a generic method that accepts and displays
 * values of different data types.
 */

public class StudentRecordSystem {

    public static <T> void displayRecord(T record) {

        System.out.println("Record: " + record);
    }

    public static void main(String[] args) {

        displayRecord("Rahul");
        displayRecord(1025);
        displayRecord(9.27);
    }
}
