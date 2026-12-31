package design_patterns.adapter.with_pattern;

import design_patterns.adapter.no_pattern.BankAccount;

public class YesBankAPI {
    
    public double checkBalance(BankAccount account) {
        return account.getBalance();
    }

    public void sendMoney(BankAccount sender, BankAccount receiver, double amount, String token) {
        if (sender.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }
        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);
        System.out.println("Transaction successful: " + amount + " transferred from " + sender.getAccountNumber() + " to " + receiver.getAccountNumber());
    }
}
