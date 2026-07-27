import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Load saved data
        Bank bank = FileManager.loadBank();

        // Create service object
        BankService service = new BankService(bank);

        boolean exit = false;

        while (!exit) {

            System.out.println("\n====================================");
            System.out.println("      BANKING INFORMATION SYSTEM");
            System.out.println("====================================");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Display All Accounts");
            System.out.println("4. Exit");

            System.out.print("\nEnter Choice : ");

            int choice;

            try {

                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:

                    register(bank);

                    FileManager.saveBank(bank);

                    break;

                case 2:

                    login(bank, service);

                    FileManager.saveBank(bank);

                    break;

                case 3:

                    bank.displayAllAccounts();

                    break;

                case 4:

                    FileManager.saveBank(bank);

                    System.out.println("\nThank You for Using Banking Information System.");

                    exit = true;

                    break;

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }

    // ===============================
    // Register
    // ===============================

    private static void register(Bank bank) {

        try {

            System.out.println("\n========== User Registration ==========");

            System.out.print("Enter Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Address : ");
            String address = sc.nextLine();

            System.out.print("Enter Contact Number : ");
            String contact = sc.nextLine();
            if (!contact.matches("\\d{10}")) {
                System.out.println("Contact number must contain exactly 10 digits.");
                return;
            }
            if (bank.contactExists(contact)) {

                System.out.println("Contact number already registered.");

                return;
            }

            System.out.print("Create Password : ");
            String password = sc.nextLine();
            if (password.length() < 6) {

                System.out.println("Password must contain at least 6 characters.");

                return;
            }

            System.out.print("Initial Deposit : ");

            double deposit = Double.parseDouble(sc.nextLine());

            if (deposit <= 0) {

                throw new InvalidAmountException(
                        "Initial deposit must be greater than zero."
                );
            }

            Account account = bank.registerAccount(
                    name,
                    address,
                    contact,
                    password,
                    deposit
            );

            System.out.println("\nRegistration Successful!");

            System.out.println("Generated Account Number : "
                    + account.getAccountNumber());

        } catch (InvalidAmountException e) {

            System.out.println(e.getMessage());

        } catch (NumberFormatException e) {

            System.out.println("Invalid Amount.");

        }
    }

    // ===============================
    // Login
    // ===============================

    private static void login(Bank bank,
                              BankService service) {

        try {

            System.out.println("\n============== LOGIN ==============");

            System.out.print("Account Number : ");

            int accountNumber =
                    Integer.parseInt(sc.nextLine());

            System.out.print("Password : ");

            String password = sc.nextLine();

            Account account =
                    bank.login(accountNumber, password);

            System.out.println("\nLogin Successful.");

            userMenu(bank, account, service);

        } catch (AuthenticationException e) {

            System.out.println(e.getMessage());

        } catch (NumberFormatException e) {

            System.out.println("Invalid Account Number.");
        }
    }

    // ===============================
    // User Menu
    // ===============================

    private static void userMenu(Bank bank,
                                 Account account,
                                 BankService service) {

        boolean logout = false;

        while (!logout) {

            System.out.println("\n====================================");
            System.out.println("Welcome " + account.getName());
            System.out.println("====================================");

            System.out.println("1. View Profile");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Fund Transfer");
            System.out.println("5. Update Account");
            System.out.println("6. Account Statement");
            System.out.println("7. Logout");

            System.out.print("\nEnter Choice : ");

            int choice;

            try {

                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Invalid Choice.");
                continue;
            }

            switch (choice) {

                case 1:

                    service.displayProfile(account);

                    break;

                case 2:

                    try {

                        System.out.print("Enter Deposit Amount : ");

                        double amount =
                                Double.parseDouble(sc.nextLine());

                        service.deposit(account, amount);

                        FileManager.saveBank(bank);

                    } catch (InvalidAmountException e) {

                        System.out.println(e.getMessage());

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid Amount.");
                    }

                    break;

                case 3:

                    try {

                        System.out.print("Enter Withdrawal Amount : ");

                        double amount =
                                Double.parseDouble(sc.nextLine());

                        service.withdraw(account, amount);

                        FileManager.saveBank(bank);

                    } catch (InvalidAmountException |
                             InsufficientFundsException e) {

                        System.out.println(e.getMessage());

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid Amount.");
                    }

                    break;

                case 4:

                    try {

                        System.out.print("Receiver Account Number : ");

                        int receiver =
                                Integer.parseInt(sc.nextLine());

                        System.out.print("Amount : ");

                        double amount =
                                Double.parseDouble(sc.nextLine());

                        service.transfer(
                                account,
                                receiver,
                                amount
                        );

                        FileManager.saveBank(bank);

                    } catch (InvalidAmountException |
                             InsufficientFundsException |
                             AccountNotFoundException e) {

                        System.out.println(e.getMessage());

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid Input.");
                    }

                    break;

                case 5:

                    updateAccount(account, service);

                    FileManager.saveBank(bank);

                    break;

                case 6:

                    service.printStatement(account);

                    break;

                case 7:

                    System.out.println("\nLogged Out Successfully.");

                    logout = true;

                    break;

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }

    // ===============================
    // Update Account
    // ===============================

    private static void updateAccount(Account account,
                                      BankService service) {

        System.out.println("\n========== Update Account ==========");

        System.out.print("Enter New Name : ");
        String name = sc.nextLine();

        System.out.print("Enter New Address : ");
        String address = sc.nextLine();

        System.out.print("Enter New Contact Number : ");
        String contact = sc.nextLine();

        System.out.print("Enter New Password : ");
        String password = sc.nextLine();

        service.updateAccount(
                account,
                name,
                address,
                contact,
                password
        );
    }

}