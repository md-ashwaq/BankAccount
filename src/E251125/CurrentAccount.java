package E251125;

public class CurrentAccount extends BankAccount{
    private double overDraftLimit;

    public CurrentAccount(long accountNumber, String accountHolder, double overDraftLimit){
        super(accountNumber,accountHolder);
        this.overDraftLimit = overDraftLimit;
    }

    @Override
    public double withdrawal(double amount) {

        if (amount > (balance + overDraftLimit)) {
            System.out.println("Overdraft Limit Exceeded! Transaction Declined." +
                    "\nAvailable balance: ₹" +  balance);
            return 0;
        } else {
            balance -= amount;
            System.out.println("Withdrawn: ₹" + amount +
                    "\n New Balance: ₹" + balance);
            return amount;
        }
    }
}
