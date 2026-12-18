public class BankAccount {
    private String owner;
    private double balance;
    private final String accountNumber;

    public BankAccount(String owner, double balance, String accountNumber) {
        this.owner = owner;
        this.accountNumber = accountNumber;
        if (balance < 0) {
            this.balance = 0;
        } else {
            this.balance = balance;
}


    }

    public void deposit(double amount) {
        if (amount < 0) System.out.println("Некорректная сумма");
        else balance += amount;
    }

    public void withdraw(double amount) {
        if (amount < 0) System.out.println("Некорректная сумма");
        else if (amount > balance) System.out.println("Недостаточно средств");
        else balance -= amount;
    }

    public double getBalance() { return balance; }
    public String getAccountNumber() { return accountNumber; }
}   