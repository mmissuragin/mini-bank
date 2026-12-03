public class Account {
    private String owner;
    private int balance;

    public  Account()
    {
        this("Unknown", 0);
    }

    public Account(String owner, int balance){
        this.owner = owner;
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative. It has been set to 0.");
            this.balance = 0;
        }
    }

    public String getOwner(){
        return owner;
    }

    public int getBalance(){
        return balance;
    }

    public boolean setOwner(String owner){
        if (!owner.isBlank()){
            this.owner = owner;
            return true;
        } else{
            return false;
        }
    }

    public void showBalance(){
        System.out.println("Your current balance: " + balance);
    }

    public boolean deposit(int amount){
        if (amount > 0){
            balance += amount;
            return true;
        } else {
            return false;
        }
    }

    public boolean withdraw(int amount){
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}