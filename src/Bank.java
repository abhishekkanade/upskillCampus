import java.io.Serializable;
import java.util.HashMap;

public class Bank implements Serializable {

    // Stores all accounts
    private HashMap<Integer, Account> accounts;

    // Used for generating unique account numbers
    private int nextAccountNumber;

    // Constructor
    public Bank() {
        accounts = new HashMap<>();
        nextAccountNumber = 1001;
    }

    // Register New Account
    public Account registerAccount(String name,
                                   String address,
                                   String contact,
                                   String password,
                                   double initialDeposit) {

        int accountNumber = nextAccountNumber++;

        Account account = new Account(
                accountNumber,
                name,
                address,
                contact,
                password,
                initialDeposit
        );

        accounts.put(accountNumber, account);

        return account;
    }

    // Find Account
    public Account getAccount(int accountNumber)
            throws AccountNotFoundException {

        Account account = accounts.get(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException(
                    "Account does not exist."
            );
        }

        return account;
    }

    // Login
    public Account login(int accountNumber, String password)
            throws AuthenticationException {

        Account account = accounts.get(accountNumber);

        if (account == null) {
            throw new AuthenticationException(
                    "Invalid Account Number."
            );
        }

        if (!account.getPassword().equals(password)) {
            throw new AuthenticationException(
                    "Incorrect Password."
            );
        }

        return account;
    }

    // Check if Account Exists
    public boolean accountExists(int accountNumber) {
        return accounts.containsKey(accountNumber);
    }

    // Get All Accounts
    public HashMap<Integer, Account> getAccounts() {
        return accounts;
    }

    // Display All Accounts (Admin purpose)
    public void displayAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("\nNo accounts registered.");
            return;
        }

        for (Account account : accounts.values()) {
            System.out.println(account);
        }
    }

    public boolean contactExists(String contact) {

        for (Account account : accounts.values()) {

            if (account.getContactNumber().equals(contact)) {
                return true;
            }
        }

        return false;
    }
}