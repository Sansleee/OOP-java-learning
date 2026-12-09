public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // Default constructor: starts with safe placeholder details.
    public BankAccount() {
        this("TEMP-000", "New Account", "Savings", 0.0);
    }

    // Parameterised constructor
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double initialBalance) {
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);

        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        this.accountNumber = accountNumber;
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.isBlank()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }
        this.accountHolder = accountHolder;
    }

    public void setAccountType(String accountType) {
        if (accountType == null ||
            (!accountType.equalsIgnoreCase("Savings") &&
             !accountType.equalsIgnoreCase("Current"))) {
            throw new IllegalArgumentException(
                "Account type must be Savings or Current."
            );
        }
        this.accountType = accountType;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public void displayAccountDetails() {
        System.out.println("Account number: " + accountNumber);
        System.out.println("Account holder: " + accountHolder);
        System.out.println("Account type: " + accountType);
        System.out.println("Balance: " + balance);
    }
}