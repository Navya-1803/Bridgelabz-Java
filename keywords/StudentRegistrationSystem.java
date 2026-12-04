/*
 * Scenario: University Student Registration System
 *
 * A university wants to maintain student registration records.
 *
 * Requirements:
 * 1. Person is the parent class containing name and age.
 * 2. The this keyword initializes instance variables.
 * 3. Student inherits the Person class.
 * 4. The super keyword calls the parent constructor.
 * 5. universityName is static and shared by all students.
 * 6. totalStudents is static and counts registered students.
 * 7. studentId is final and cannot be reassigned.
 */

class Person {

    String name;
    int age;

    // this refers to the current object.
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Student extends Person {

    static String universityName = "SRM University";
    static int totalStudents = 0;

    final int studentId;

    Student(int studentId, String name, int age) {

        // Calls the parent class constructor.
        super(name, age);

        this.studentId = studentId;
        totalStudents++;
    }

    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("University: " + universityName);
    }

    // Static method belongs to the class.
    static void displayTotalStudents() {
        System.out.println("Total Students: " + totalStudents);
    }
}

public class StudentRegistrationSystem {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Rahul", 20);
        Student s2 = new Student(102, "Priya", 21);
        Student s3 = new Student(103, "Amit", 19);

        System.out.println("===== STUDENT DETAILS =====");

        s1.displayDetails();
        System.out.println();

        s2.displayDetails();
        System.out.println();

        s3.displayDetails();

        System.out.println("\n===== REGISTRATION SUMMARY =====");

        Student.displayTotalStudents();
    }
}