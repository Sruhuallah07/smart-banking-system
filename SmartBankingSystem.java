import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {
    private String accountHolder;
    private int accountNumber;
    private double balance;
    private ArrayList<String> transactionHistory;

    // Constructor
    public BankAccount(String name, int accNo) {
        accountHolder = name;
        accountNumber = accNo;
        balance = 0;
        transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance 0");
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: " + amount);
            System.out.println("✅ Amount Deposited Successfully!");
        } else {
            System.out.println("❌ Invalid Amount!");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: " + amount);
            System.out.println("✅ Withdrawal Successful!");
        } else {
            System.out.println("❌ Insufficient Balance or Invalid Amount!");
        }
    }

    // Check Balance
    public void checkBalance() {
        System.out.println("💰 Current Balance: " + balance);
    }

    // Show Transaction History
    public void showTransactions() {
        System.out.println("\n📜 Transaction History:");
        for (String t : transactionHistory) {
            System.out.println(t);
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}

public class SmartBankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<BankAccount> accounts = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== SMART BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    accounts.add(new BankAccount(name, accNo));
                    System.out.println("✅ Account Created Successfully!");
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    BankAccount acc1 = findAccount(accounts, accNo);
                    if (acc1 != null) {
                        System.out.print("Enter Amount to Deposit: ");
                        double amt = sc.nextDouble();
                        acc1.deposit(amt);
                    } else {
                        System.out.println("❌ Account Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    BankAccount acc2 = findAccount(accounts, accNo);
                    if (acc2 != null) {
                        System.out.print("Enter Amount to Withdraw: ");
                        double amt = sc.nextDouble();
                        acc2.withdraw(amt);
                    } else {
                        System.out.println("❌ Account Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    BankAccount acc3 = findAccount(accounts, accNo);
                    if (acc3 != null) {
                        acc3.checkBalance();
                    } else {
                        System.out.println("❌ Account Not Found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    BankAccount acc4 = findAccount(accounts, accNo);
                    if (acc4 != null) {
                        acc4.showTransactions();
                    } else {
                        System.out.println("❌ Account Not Found!");
                    }
                    break;

                case 6:
                    System.out.println("👋 Thank you for using Smart Banking System!");
                    break;

                default:
                    System.out.println("❌ Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    // Method to find account
    public static BankAccount findAccount(ArrayList<BankAccount> accounts, int accNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }
        return null;
    }
}