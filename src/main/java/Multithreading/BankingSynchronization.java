
package Multithreading;

public class BankingSynchronization {

    static class BankAccount {

        private double balance;

        BankAccount(double balance) {
            this.balance = balance;
        }

        // Only one thread can execute this method at a time
        public synchronized void deposit(double amount) {

            if (amount <= 0) {
                throw new IllegalArgumentException(
                        "Deposit amount must be positive");
            }

            balance += amount;
        }

        public synchronized boolean withdraw(double amount) {

            if (amount <= 0) {
                throw new IllegalArgumentException(
                        "Withdrawal amount must be positive");
            }

            if (balance >= amount) {
                balance -= amount;
                return true;
            }

            return false;
        }

        public synchronized double getBalance() {
            return balance;
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        BankAccount account = new BankAccount(10000);

        Runnable depositTask = () -> {
            for (int i = 0; i < 100; i++) {
                account.deposit(100);
            }
        };

        Thread branch1 = new Thread(depositTask);
        Thread branch2 = new Thread(depositTask);
        Thread branch3 = new Thread(depositTask);

        branch1.start();
        branch2.start();
        branch3.start();

        branch1.join();
        branch2.join();
        branch3.join();

        System.out.println("===== BANK ACCOUNT =====");

        System.out.println("Final Balance: "
                + account.getBalance());
    }
}
