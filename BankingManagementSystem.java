import java.util.HashMap;
import java.util.Scanner;

class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void transfer(BankAccount receiver, double amount) {
        if (amount <= balance) {
            balance -= amount;
            receiver.balance += amount;

            System.out.println("₹" + amount + " transferred successfully.");
        } else {
            System.out.println("Insufficient balance for transfer.");
        }
    }

    // Display Account Details
    public void displayDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Balance        : ₹" + balance);
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}

public class BankingManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, BankAccount> accounts = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Balance Inquiry");
            System.out.println("5. Transfer Money");
            System.out.println("6. View Account Details");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:

                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine();

                    if (accounts.containsKey(accNo)) {
                        System.out.println("Account already exists.");
                        break;
                    }

                    System.out.print("Enter Account Holder Name: ");
                    String holder = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    BankAccount newAccount =
                            new BankAccount(accNo, holder, balance);

                    accounts.put(accNo, newAccount);

                    System.out.println("Account created successfully.");
                    break;

                case 2:

                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();

                    if (accounts.containsKey(accNo)) {

                        System.out.print("Enter Deposit Amount: ");
                        double depositAmount = sc.nextDouble();

                        accounts.get(accNo).deposit(depositAmount);

                    } else {
                        System.out.println("Account not found.");
                    }

                    break;

                case 3:

                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();

                    if (accounts.containsKey(accNo)) {

                        System.out.print("Enter Withdrawal Amount: ");
                        double withdrawAmount = sc.nextDouble();

                        accounts.get(accNo).withdraw(withdrawAmount);

                    } else {
                        System.out.println("Account not found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();

                    if (accounts.containsKey(accNo)) {

                        System.out.println("Current Balance: ₹"
                                + accounts.get(accNo).getBalance());

                    } else {
                        System.out.println("Account not found.");
                    }

                    break;

                case 5:

                    System.out.print("Enter Sender Account Number: ");
                    String senderAcc = sc.nextLine();

                    System.out.print("Enter Receiver Account Number: ");
                    String receiverAcc = sc.nextLine();

                    if (accounts.containsKey(senderAcc)
                            && accounts.containsKey(receiverAcc)) {

                        System.out.print("Enter Transfer Amount: ");
                        double transferAmount = sc.nextDouble();

                        accounts.get(senderAcc)
                                .transfer(accounts.get(receiverAcc),
                                        transferAmount);

                    } else {
                        System.out.println("Invalid account number(s).");
                    }

                    break;

                case 6:

                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextLine();

                    if (accounts.containsKey(accNo)) {

                        accounts.get(accNo).displayDetails();

                    } else {
                        System.out.println("Account not found.");
                    }

                    break;

                case 7:
                    System.out.println("Thank you for using the Banking System.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}