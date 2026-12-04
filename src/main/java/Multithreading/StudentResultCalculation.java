
package Multithreading;

import java.util.*;
import java.util.concurrent.*;

public class StudentResultCalculation {

    static class StudentResult implements Callable<Double> {

        private final String studentName;
        private final int[] marks;

        StudentResult(String studentName, int[] marks) {
            this.studentName = studentName;
            this.marks = marks.clone();
        }

        @Override
        public Double call() {

            if (marks.length == 0) {
                throw new IllegalArgumentException(
                        "Marks cannot be empty");
            }

            int total = 0;

            for (int mark : marks) {

                if (mark < 0 || mark > 100) {
                    throw new IllegalArgumentException(
                            "Invalid marks");
                }

                total += mark;
            }

            return (double) total / marks.length;
        }

        String getStudentName() {
            return studentName;
        }
    }

    public static void main(String[] args)
            throws InterruptedException, ExecutionException {

        StudentResult student1 = new StudentResult(
                "Rahul", new int[]{80, 90, 85});

        StudentResult student2 = new StudentResult(
                "Priya", new int[]{95, 92, 98});

        FutureTask<Double> task1 =
                new FutureTask<>(student1);

        FutureTask<Double> task2 =
                new FutureTask<>(student2);

        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);

        t1.start();
        t2.start();

        System.out.println("===== STUDENT RESULTS =====");

        System.out.println(student1.getStudentName()
                + " Percentage: " + task1.get());

        System.out.println(student2.getStudentName()
                + " Percentage: " + task2.get());
    }
}
