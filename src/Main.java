import java.util.*;

public class Main {

    // метод показа меню
    static void printMenu() {
        System.out.println("Please choose an operation:");
        System.out.println("Enter 1: View balance");
        System.out.println("Enter 2: Deposit money");
        System.out.println("Enter 3: Withdraw money");
        System.out.println("Enter 4: Exit");
    }

    public static void main(String[] args) {

        Account myAccount = new Account("Maksim", 1000);

        System.out.println("Welcome, " + myAccount.getOwner() + "! " + "Your account number is " + myAccount.getAccountNumber());
        printMenu();

        Scanner in = new Scanner(System.in);
        int a = in.nextInt();

        while (a != 4) {
            if (a == 1) {
                myAccount.showBalance();
            } else if (a == 2) {
                System.out.println("Enter the deposit amount:");
                int depositAmount = in.nextInt();
                if (myAccount.deposit(depositAmount)){
                    System.out.println("Success. Deposit completed.");
                } else {
                    System.out.println("The amount must be at least 1. Please try again.");
                }
                myAccount.showBalance();
            } else if (a == 3) {
                System.out.println("Enter the withdrawal amount:");
                int withdrawAmount = in.nextInt();
                if (myAccount.withdraw(withdrawAmount)) {
                    System.out.println("Success. Withdrawal completed.");
                    myAccount.showBalance();
                } else {
                    System.out.println("Insufficient funds.");
                    myAccount.showBalance();
                }
            } else {
                System.out.println("Please enter a valid command from the list.");
            }

            printMenu();
            a = in.nextInt();
        }
        System.out.println("Goodbye!");
    }
}