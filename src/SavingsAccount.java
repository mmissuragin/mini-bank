public class SavingsAccount extends Account{

    private double interestRate;

    public SavingsAccount(Customer owner, int balance, double interestRate){
        super(owner, balance);
        this.interestRate = interestRate;
    }

    public void addInterest(){
        int currentBalance = getBalance();
        int amount = (int) (currentBalance * interestRate);
        deposit(amount);
    }

    public double getInterestRate() {
        return interestRate;
    }
}

