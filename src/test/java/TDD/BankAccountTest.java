
package TDD;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void testInitialBalance() {

        BankAccount account = new BankAccount(5000);

        assertEquals(5000, account.getBalance(), 0.001);
    }

    @Test
    void testDeposit() {

        BankAccount account = new BankAccount(5000);

        account.deposit(2000);

        assertEquals(7000, account.getBalance(), 0.001);
    }

    @Test
    void testWithdrawal() {

        BankAccount account = new BankAccount(5000);

        account.withdraw(1500);

        assertEquals(3500, account.getBalance(), 0.001);
    }

    @Test
    void testInsufficientBalance() {

        BankAccount account = new BankAccount(1000);

        assertThrows(
                IllegalStateException.class,
                () -> account.withdraw(2000)
        );
    }

    @Test
    void testNegativeDeposit() {

        BankAccount account = new BankAccount(1000);

        assertThrows(
                IllegalArgumentException.class,
                () -> account.deposit(-500)
        );
    }

    @Test
    void testNegativeInitialBalance() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new BankAccount(-1000)
        );
    }
}
