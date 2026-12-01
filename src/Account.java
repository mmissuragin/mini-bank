public class Account {
    String owner;
    private int balance;

    public void showBalance(){
        System.out.println("Your current balance: " + balance);
    }

    public void deposit(int amount){
        balance += amount;
    }

    public boolean withdraw(int amount){
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}