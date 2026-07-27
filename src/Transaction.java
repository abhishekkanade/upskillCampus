import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction implements Serializable {

    private String transactionType;
    private double amount;
    private double balanceAfterTransaction;
    private String dateTime;

    // Constructor
    public Transaction(String transactionType, double amount, double balanceAfterTransaction) {

        this.transactionType = transactionType;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        this.dateTime = LocalDateTime.now().format(formatter);
    }

    // Getters
    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfterTransaction() {
        return balanceAfterTransaction;
    }

    public String getDateTime() {
        return dateTime;
    }

    @Override
    public String toString() {

        return String.format(
                "%-20s %-12s ₹%-10.2f Balance : ₹%.2f",
                dateTime,
                transactionType,
                amount,
                balanceAfterTransaction
        );
    }
}