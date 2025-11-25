package E251125;

public class BankAccount {
    private long accountNumber;
    private String accountHolder;
    protected double balance;

    // constructor
    public BankAccount(long accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;

        this.balance = 0.0;
    }

    // getter methods
    public long getAccountNumber() {return accountNumber;}
    public String getAccountHolder() {return accountHolder;}
    public double getBalance() {return balance;}

    // setter methods
    private void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;}
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;}
    private void setBalance(double balance) {
        this.balance = balance;}

    // Deposit
    public double deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return amount;
        } else {
            System.out.println("Error: Deposit amount must be positive.");
            return 0;
        }
    }
//    public double deposit(double amount) {
//        balance += amount;
//        return amount;
//    }

    // Withdrawal
    public double withdrawal(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance! Cannot process withdrawal " +
                    "\nAvailable Balance: " + balance);

            return 0;
        } else {
            balance -= amount;
            System.out.println("Amount: " + amount + " Withdrawn Successfully"
                    + "\nRemaining Balance: " + balance);

            return amount;
        }
    }
}