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

    // метод показа баланса
    static void showBalance(int balance){
        System.out.println("Your current balance: " + balance);
    }

    // метод пополнения счета
    static int addPayment(int balance, Scanner in){
        int payment = in.nextInt();
        balance += payment;
        System.out.println("Success. Your current balance: " + balance);
        return balance;
    }

    // метод снятия средств
    static int withdrawMoney(int balance, Scanner in){
        System.out.println("Your current balance: " + balance + ". Enter the withdrawal amount:");
        int withdrawal = in.nextInt();

        while (withdrawal > balance) {
            System.out.println("Insufficient funds. Your current balance: " + balance + ". Enter a different amount:");
            withdrawal = in.nextInt();
        }
        balance -= withdrawal;
        System.out.println("Success. Your current balance: " + balance);
        return balance;
    }

    // метод подсчёта баланса по массиву операций
    static int calculateBalance(int[] operations){
        int balance = 0;
        for (int i = 0; i < operations.length; i++){
            balance += operations[i];
        }
        return balance;
    }


    public static void main(String[] args) {

        Account firstAccount = new Account();
        firstAccount.owner = "Maksim";
        firstAccount.balance = 100;

        Account secondAccount = new Account();
        secondAccount.owner = "Kate";
        secondAccount.balance = 1000;

        System.out.println(firstAccount.owner + ": " + firstAccount.balance);
        System.out.println(secondAccount.owner + ": " + secondAccount.balance);

        System.out.println("Welcome!");
        printMenu();

        Scanner in = new Scanner(System.in);
        int a = in.nextInt();

        int balance = 0;

        while (a != 4) {
            if (a == 1) {
                showBalance(balance);
            } else if (a == 2) {
                System.out.println("Enter the deposit amount:");
                balance = addPayment(balance, in);
            } else if (a == 3) {
                balance = withdrawMoney(balance, in);
            } else {
                System.out.println("Please enter a valid command from the list.");
            }

            printMenu();
            a = in.nextInt();

        }
        System.out.println("Goodbye!");
    }
}