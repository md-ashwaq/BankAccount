package E251125;

public class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(long accountNumber, String accountHolder, double interestRate) {
        super(accountNumber, accountHolder);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        double interest = (balance * interestRate) / 100;
        deposit(interest);
        System.out.println("Interest of ₹" + interest + " added. " +
                "\nNew Balance: ₹" + balance);
    }
}
