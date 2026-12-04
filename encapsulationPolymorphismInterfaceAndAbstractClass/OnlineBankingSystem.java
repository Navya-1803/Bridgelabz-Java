/*
 * Scenario: Online Payment System
 *
 * Develop an online payment system supporting multiple payment methods.
 *
 * 1. Payment is an interface defining payment-related operations.
 * 2. PaymentDetails is an abstract class containing common transaction details.
 * 3. Transaction details are private to achieve encapsulation.
 * 4. CreditCardPayment, UPIPayment and NetBankingPayment
 *    inherit PaymentDetails and implement the Payment interface.
 * 5. Each class provides its own implementation of makePayment().
 * 6. Runtime polymorphism is demonstrated using Payment references.
 */

// Interface defining payment operations.
interface Payment {

    void makePayment(double amount);

    void displayPaymentDetails();
}

// Abstract class containing common payment details.
abstract class PaymentDetails {

    private String transactionId;
    private double amount;

    public PaymentDetails(String transactionId) {
        this.transactionId = transactionId;
    }

    // Getters and setters for encapsulation.
    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount > 0) {
            this.amount = amount;
        }
    }
}

// Credit card payment implementation.
class CreditCardPayment extends PaymentDetails implements Payment {

    public CreditCardPayment(String transactionId) {
        super(transactionId);
    }

    @Override
    public void makePayment(double amount) {
        setAmount(amount);

        System.out.println("Payment made using Credit Card.");
        System.out.println("Amount: " + getAmount());
    }

    @Override
    public void displayPaymentDetails() {
        System.out.println("Transaction ID: " + getTransactionId());
        System.out.println("Payment Amount: " + getAmount());
    }
}

// UPI payment implementation.
class UPIPayment extends PaymentDetails implements Payment {

    public UPIPayment(String transactionId) {
        super(transactionId);
    }

    @Override
    public void makePayment(double amount) {
        setAmount(amount);

        System.out.println("Payment made using UPI.");
        System.out.println("Amount: " + getAmount());
    }

    @Override
    public void displayPaymentDetails() {
        System.out.println("Transaction ID: " + getTransactionId());
        System.out.println("Payment Amount: " + getAmount());
    }
}

// Net banking payment implementation.
class NetBankingPayment extends PaymentDetails implements Payment {

    public NetBankingPayment(String transactionId) {
        super(transactionId);
    }

    @Override
    public void makePayment(double amount) {
        setAmount(amount);

        System.out.println("Payment made using Net Banking.");
        System.out.println("Amount: " + getAmount());
    }

    @Override
    public void displayPaymentDetails() {
        System.out.println("Transaction ID: " + getTransactionId());
        System.out.println("Payment Amount: " + getAmount());
    }
}

public class OnlinePaymentSystem {

    public static void main(String[] args) {

        // Interface references demonstrate runtime polymorphism.
        Payment payment1 = new CreditCardPayment("TXN101");
        Payment payment2 = new UPIPayment("TXN102");
        Payment payment3 = new NetBankingPayment("TXN103");

        System.out.println("----- Credit Card Payment -----");
        payment1.makePayment(5000);
        payment1.displayPaymentDetails();

        System.out.println("\n----- UPI Payment -----");
        payment2.makePayment(2500);
        payment2.displayPaymentDetails();

        System.out.println("\n----- Net Banking Payment -----");
        payment3.makePayment(10000);
        payment3.displayPaymentDetails();
    }
}