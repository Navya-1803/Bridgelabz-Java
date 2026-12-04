
package Multithreading;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

public class TaskCancellationSystem {

    static class ReportTask implements Runnable {

        private final CountDownLatch started =
                new CountDownLatch(1);

        private final AtomicBoolean cancelled =
                new AtomicBoolean(false);

        @Override
        public void run() {

            started.countDown();

            try {
                while (!Thread.currentThread().isInterrupted()) {

                    System.out.println("Generating report...");

                    Thread.sleep(100);
                }

            } catch (InterruptedException e) {

                // Restore interrupted status
                Thread.currentThread().interrupt();

                cancelled.set(true);

                System.out.println("Report generation cancelled.");
            }
        }

        void awaitStarted() throws InterruptedException {
            started.await();
        }

        boolean isCancelled() {
            return cancelled.get();
        }
    }

    public static boolean cancelReport()
            throws InterruptedException {

        ReportTask task = new ReportTask();

        Thread reportThread = new Thread(task);

        reportThread.start();

        // Ensure the task has started before interrupting it
        task.awaitStarted();

        reportThread.interrupt();

        reportThread.join();

        return task.isCancelled();
    }

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("===== REPORT GENERATION =====");

        boolean cancelled = cancelReport();

        System.out.println("Cancellation Successful: "
                + cancelled);
    }
}
