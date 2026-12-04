
package Multithreading;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankingSynchronizationTest {

    @Test
    void testDeposit() {

        BankingSynchronization.BankAccount account =
                new BankingSynchronization.BankAccount(1000);

        account.deposit(500);

        assertEquals(1500, account.getBalance(), 0.001);
    }

    @Test
    void testSuccessfulWithdrawal() {

        BankingSynchronization.BankAccount account =
                new BankingSynchronization.BankAccount(1000);

        assertTrue(account.withdraw(400));

        assertEquals(600, account.getBalance(), 0.001);
    }

    @Test
    void testInsufficientBalance() {

        BankingSynchronization.BankAccount account =
                new BankingSynchronization.BankAccount(500);

        assertFalse(account.withdraw(1000));

        assertEquals(500, account.getBalance(), 0.001);
    }

    @Test
    void testConcurrentDeposits() throws InterruptedException {

        BankingSynchronization.BankAccount account =
                new BankingSynchronization.BankAccount(0);

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                account.deposit(10);
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        assertEquals(20000, account.getBalance(), 0.001);
    }
}
