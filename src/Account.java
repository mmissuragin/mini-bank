public class Account {
    private static int lastAccountNumber;
    private  int accountNumber;
    private Customer owner;
    private int balance;

    public Account() {
        this(new Customer("Unknown", "Unknown"), 0);
    }

    public Account(Customer owner, int balance) {
        lastAccountNumber++;
        this.accountNumber = lastAccountNumber;
        this.owner = owner;
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative. It has been set to 0.");
            this.balance = 0;
        }
    }

    public Customer getOwner() {
        return owner;
    }

    public int getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public boolean setOwner(Customer owner) {
        if (owner != null){
            this.owner = owner;
            return true;
        } else {
            return false;
        }
    }

    public void showBalance() {
        System.out.println("Your current balance: " + balance);
    }

    public boolean deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            Transaction newTransaction = new Transaction(amount, OperationType.DEPOSIT);
            System.out.println(newTransaction);
            return true;
        } else {
            return false;
        }
    }

    public boolean withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            Transaction newTransaction = new Transaction(amount, OperationType.WITHDRAWAL);
            System.out.println(newTransaction);
            return true;
        }
        return false;
    }

    @Override
    public String toString(){
        return "Account #" + accountNumber + ", owner: " + owner + ", balance: " + balance;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        } else if (obj instanceof Account other) {
            return this.accountNumber == other.accountNumber;
        } else {
            return false;
        }
    }
}