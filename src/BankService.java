import java.util.ArrayList;

public class BankService {

    private Bank bank;

    // Constructor
    public BankService(Bank bank) {
        this.bank = bank;
    }

    // Deposit
    public void deposit(Account account, double amount)
            throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be greater than zero."
            );
        }

        account.deposit(amount);

        System.out.println("\nDeposit Successful!");
        System.out.println("Amount Deposited : ₹" + amount);
        System.out.println("Current Balance  : ₹" + account.getBalance());
    }

    // Withdraw
    public void withdraw(Account account, double amount)
            throws InvalidAmountException,
            InsufficientFundsException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be greater than zero."
            );
        }

        if (amount > account.getBalance()) {
            throw new InsufficientFundsException(
                    "Insufficient Balance."
            );
        }

        account.withdraw(amount);

        System.out.println("\nWithdrawal Successful!");
        System.out.println("Amount Withdrawn : ₹" + amount);
        System.out.println("Current Balance  : ₹" + account.getBalance());
    }

    // Fund Transfer
    public void transfer(Account sender,
                         int receiverAccountNo,
                         double amount)
            throws InvalidAmountException,
            InsufficientFundsException,
            AccountNotFoundException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be greater than zero."
            );
        }

        if (amount > sender.getBalance()) {
            throw new InsufficientFundsException(
                    "Insufficient Balance."
            );
        }

        Account receiver = bank.getAccount(receiverAccountNo);

        if (sender.getAccountNumber() == receiver.getAccountNumber()) {
            throw new InvalidAmountException(
                    "Cannot transfer to the same account."
            );
        }

        sender.transferSent(amount);
        receiver.transferReceived(amount);

        System.out.println("\nTransfer Successful!");
        System.out.println("Transferred Amount : ₹" + amount);

        System.out.println("\nSender Balance : ₹"
                + sender.getBalance());

    }

    // Update Profile
    public void updateAccount(Account account,
                              String name,
                              String address,
                              String contact,
                              String password) {

        account.setName(name);
        account.setAddress(address);
        account.setContactNumber(contact);
        account.setPassword(password);

        System.out.println("\nAccount updated successfully.");
    }

    // View Statement
    public void printStatement(Account account) {

        ArrayList<Transaction> list =
                account.getTransactions();

        System.out.println("\n===========================================");
        System.out.println("ACCOUNT STATEMENT");
        System.out.println("===========================================");

        System.out.println("Account Number : "
                + account.getAccountNumber());

        System.out.println("Account Holder : "
                + account.getName());

        System.out.println("-------------------------------------------");

        if (list.isEmpty()) {

            System.out.println("No Transactions Found.");

        } else {

            System.out.printf("%-20s %-20s %-12s %-15s%n",
                    "Date",
                    "Type",
                    "Amount",
                    "Balance");

            System.out.println("---------------------------------------------------------------");

            for (Transaction t : list) {
                System.out.println(t);
            }
        }

        System.out.println("-------------------------------------------");
        System.out.println("Available Balance : ₹"
                + account.getBalance());
    }

    // Display Profile
    public void displayProfile(Account account) {

        System.out.println(account);
    }

}