public class Main {
    public static void main(String[] args) {
        // Create an account with the default constructor.
        BankAccount account1 = new BankAccount();

        // Update appropriate details with setters.
        account1.setAccountNumber("ACC1001");
        account1.setAccountHolder("Amina Hassan");
        account1.setAccountType("Savings");

        // Create another account with the parameterised constructor.
        BankAccount account2 = new BankAccount(
            "ACC1002", "Brian Otieno", "Current", 5000.0
        );

        // Access information using getters.
        System.out.println(account1.getAccountHolder()
            + "'s account number is " + account1.getAccountNumber());

        // Deposit and withdraw from the first account.
        System.out.println("Deposit accepted: " + account1.deposit(2000.0));
        System.out.println("Withdrawal accepted: " + account1.withdraw(500.0));

        // Show invalid transactions.
        System.out.println("Negative deposit accepted: "
            + account1.deposit(-100.0));
        System.out.println("Excess withdrawal accepted: "
            + account1.withdraw(100000.0));

        System.out.println("\nAccount 1:");
        account1.displayAccountDetails();

        System.out.println("\nAccount 2:");
        account2.displayAccountDetails();
    }
}