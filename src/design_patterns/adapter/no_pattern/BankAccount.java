package design_patterns.adapter.no_pattern;

public class BankAccount {
    private String holder;
    private String accountNumber;
    private double balance;

    public BankAccount(String holder, String accountNumber, int balance) {
        this.holder = holder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getHolder() {
        return holder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
