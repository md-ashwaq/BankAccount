package E251125;
import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // We will store the account here
        BankAccount userAccount = null;

        System.out.println();
        System.out.println("--- Welcome to the Bank ---");

        // 1. Gather User Details
        System.out.print("Enter Account Number: ");
        long tempNum = sc.nextLong();
        sc.nextLine(); // Consume Enter key

        System.out.print("Enter Account Holder Name: ");
        String tempName = sc.nextLine();

        // 2. Account Selection (Happens Once)
        System.out.println("\nSelect Account Type to Open:" +
                "\n[1] Savings Account (Earns Interest)" +
                "\n[2] Current Account (Has Overdraft)");
        int choice = sc.nextInt();

        if (choice == 1) {
            // Interest rate 5.0 means 5%
            userAccount = new SavingsAccount(tempNum, tempName, 5.0);
            System.out.println(">> Savings Account Opened Successfully!");
        } else if (choice == 2) {
            // Overdraft limit 5000
            userAccount = new CurrentAccount(tempNum, tempName, 5000.0);
            System.out.println(">> Current Account Opened Successfully!");
        } else {
            System.out.println("Invalid Selection. Exiting.");
            System.exit(0);
        }

        // 3. The Transaction Menu (The Inner Loop)
        int action;
        do {
            System.out.println("\n-----------------------------");
            System.out.println("Hello, " + userAccount.getAccountHolder());
            System.out.println("Current Balance: ₹" + userAccount.getBalance());
            System.out.println("-----------------------------");
            System.out.println("[1] Deposit");
            System.out.println("[2] Withdraw");

            // Only show "Add Interest" if it's a Savings Account
            if (userAccount instanceof SavingsAccount) {
                System.out.println("[3] Add Interest (Savings Only)");
            }

            System.out.println("[0] Exit");
            System.out.print("Choose Action: ");
            action = sc.nextInt();

            switch (action) {
                case 1: // Deposit
                    System.out.print("Enter amount to deposit: ₹");
                    double depAmt = sc.nextDouble();
                    if(depAmt > 0) {
                        userAccount.deposit(depAmt);
                        System.out.println("Deposited!");
                    } else {
                        System.out.println("Invalid Amount.");
                    }
                    break;

                case 2: // Withdraw
                    System.out.print("Enter amount to withdraw: ₹");
                    double withAmt = sc.nextDouble();
                    userAccount.withdrawal(withAmt); // Logic handled in classes
                    break;

                case 3: // Add Interest
                    if (userAccount instanceof SavingsAccount) {
                        // We have to cast it back to SavingsAccount to use the specific method
                        ((SavingsAccount) userAccount).addInterest();
                    } else {
                        System.out.println("Option not available for Current Accounts.");
                    }
                    break;

                case 0:
                    System.out.println("Thank you for banking with us!" +
                            "\n----PLEASE VISIT AGAIN!----" +
                            "\n ₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹₹");
                    break;

                default:
                    System.out.println("Invalid Option.");
            }
        } while (action != 0);
    }
}

//package E251125;
////import java.lang.classfile.instruction.SwitchCase;
//import java.util.Scanner;
//
//public class Bank {
//    public static void main (String[] args){
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("--- Welcome to the Bank ---");
//
//        //gathering user details
//        System.out.print("Enter Account Number: ");
//        long tempNum = sc.nextLong();
//
//        sc.nextLine();
//
//        System.out.print("Enter Account Holder Name: ");
//        String tempName = sc.nextLine();
//
//
//        SavingsAccount sa = new SavingsAccount(tempNum, tempName, 0.05);
//        CurrentAccount ca = new CurrentAccount(tempNum, tempName, 5000.0);
//
//        int option;
//        do {
//            System.out.println("Please Select an Option: " +
//                    "\n [1] For Savings Account" +
//                    "\n [2] For Current Account" +
//                    "\n [3] TO EXIT!");
//            System.out.println("--------> ");
//            option = sc.nextInt();
//
//            switch (option) {
//                case 1:
//                    // ----------------- savings account -----------------
//                    System.out.println("Savings Account Created Successfully!");
//                    System.out.println("Holder: " + sa.getAccountHolder());
//                    System.out.println("Balance: " + sa.getBalance());
//
//                    System.out.print("Enter amount to deposit: ");
//                    double depAmount_savings = sc.nextDouble();
//                    sa.deposit(depAmount_savings);
//
//                    System.out.println("New Balance: " + sa.getBalance());
//
//                    System.out.print("Enter amount to withdraw: ");
//                    double withdrawAmount_savings = sc.nextDouble();
//                    sa.withdrawal(withdrawAmount_savings);
//
//                    System.out.println("======================");
//                    break;
//
//                case 2:
//                    // ----------------- current account -----------------
//                    System.out.println("Current Account Created Successfully!");
//                    System.out.println("Holder: " + ca.getAccountHolder());
//                    System.out.println("Balance: " + ca.getBalance());
//
//                    System.out.print("Enter amount to deposit: ");
//                    double depAmount_current = sc.nextDouble();
//                    ca.deposit(depAmount_current);
//
//                    System.out.println("New Balance: " + ca.getBalance());
//
//                    System.out.print("Enter amount to withdraw: ");
//                    double withdrawAmount_current = sc.nextDouble();
//                    ca.withdrawal(withdrawAmount_current);
//
//                    System.out.println("======================");
//                    break;
//
//                case 3:
//                    System.out.println("Thank you for using our Service" +
//                            "\n----PLEASE VISIT AGAIN!----");
//                    break;
//            }
//        } while (option != 3);
//
//
//
//
//
//    }
//}
