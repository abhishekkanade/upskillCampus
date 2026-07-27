import java.io.Serializable;
import java.util.ArrayList;

public class Account implements Serializable {

    private int accountNumber;
    private String name;
    private String address;
    private String contactNumber;
    private String password;
    private double balance;

    private ArrayList<Transaction> transactions;

    // Constructor
    public Account(int accountNumber, String name, String address,
                   String contactNumber, String password, double initialDeposit) {

        this.accountNumber = accountNumber;
        this.name = name;
        this.address = address;
        this.contactNumber = contactNumber;
        this.password = password;
        this.balance = initialDeposit;

        transactions = new ArrayList<>();

        // Record initial deposit
        transactions.add(new Transaction(
                "Account Opened",
                initialDeposit,
                balance
        ));
    }

    // Getters

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getPassword() {
        return password;
    }

    public double getBalance() {
        return balance;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Deposit

    public void deposit(double amount) {

        amount = Math.round(amount * 100.0) / 100.0;
        balance += amount;

        transactions.add(new Transaction(
                "Deposit",
                amount,
                balance
        ));
    }

    // Withdraw

    public void withdraw(double amount) {

        balance -= amount;

        transactions.add(new Transaction(
                "Withdraw",
                amount,
                balance
        ));
    }

    // Transfer Sent

    public void transferSent(double amount) {

        balance -= amount;

        transactions.add(new Transaction(
                "Transfer Sent",
                amount,
                balance
        ));
    }

    // Transfer Received

    public void transferReceived(double amount) {

        balance += amount;

        transactions.add(new Transaction(
                "Transfer Received",
                amount,
                balance
        ));
    }

    @Override
    public String toString() {

        return "\n--------------------------------------" +
                "\nAccount Number : " + accountNumber +
                "\nName           : " + name +
                "\nAddress        : " + address +
                "\nContact        : " + contactNumber +
                "\nBalance        : ₹" + String.format("%.2f", balance) +
                "\n--------------------------------------";
    }
}